package com.aditya.cartapp.presentation.feature.cart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aditya.cartapp.domain.model.Product
import com.aditya.cartapp.domain.repository.CartRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CartViewModel @Inject constructor(
    private val cartRepository: CartRepository
) : ViewModel() {

    private val _state = MutableStateFlow(CartState())
    val state: StateFlow<CartState> = _state.asStateFlow()

    private  val _events = MutableSharedFlow<CartEvents>()
    val events = _events.asSharedFlow()


    init {
        loadCartItems()
    }

    private fun loadCartItems() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)
            try {
                cartRepository.getCartItems().collect { items ->
                    val total = items.sumOf { it.price }
                    val totalItems = items.size

                    _state.value = _state.value.copy(
                        cartItems = items,
                        totalPrice = total,
                        totalItems = totalItems,
                        isLoading = false,
                        error = null
                    )
                }
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    isLoading = false,
                    error = e.message ?: "Failed to load cart"
                )
            }
        }
    }

    fun addToCart(product: Product) {
        viewModelScope.launch {
            try {
                cartRepository.addToCart(product)
                _events.emit(CartEvents.AddToCart)

            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    error = e.message ?: "Failed to add to cart"
                )
            }
        }
    }

    fun removeFromCart(productId: Int) {
        viewModelScope.launch {
            try {
                cartRepository.removeFromCart(productId)
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    error = e.message ?: "Failed to remove from cart"
                )
            }
        }
    }

    fun clearCart() {
        viewModelScope.launch {
            try {
                cartRepository.clearCart()
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    error = e.message ?: "Failed to clear cart"
                )
            }
        }
    }


    fun onBrowseClicked() {
        viewModelScope.launch {
            _events.emit(CartEvents.NavigateToProductScreen)
        }
    }

    sealed class CartEvents{
        data object AddToCart: CartEvents()
        data object RemoveFromCart: CartEvents()
        data object NavigateToProductScreen: CartEvents()

    }
}


data class CartState(
    val cartItems: List<Product> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val totalPrice: Double = 0.0,
    val totalItems: Int = 0
)