package com.practice.marketplace

abstract class MarketplaceAction {
    abstract fun execute(cart: Cart, product: Product? = null)
}
//Додавання товару
class AddProductAction : MarketplaceAction() {
    override fun execute(cart: Cart, product: Product?) {
        if (product != null) {
            cart.addProduct(product)
            println("Added ${product.name} to cart.")
        }
    }
}

//Видалення товару
class RemoveProductAction : MarketplaceAction() {
    override fun execute(cart: Cart, product: Product?) {
        if (product != null) {
            cart.removeProduct(product)
            println("Removed ${product.name} from cart.")
        }
    }
}

//Перегляд вмісту
class ViewCartAction : MarketplaceAction() {
    override fun execute(cart: Cart, product: Product?) {
        println("Cart contains:")
        if (cart.products.isEmpty()) {
            println("Cart is empty.")
        } else {
            cart.products.forEach { println("- ${it.name}: ${it.price}$") }
            println("Total: ${cart.totalPrice()}$")
        }
    }
}
