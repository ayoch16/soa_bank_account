public class main {
     public main() {

        cart cart = new cart();

        cart.addProduct(new product("Laptop", 30000));

        cart.addProduct(new product("phone", 15000));

        cart.addProduct(new product("Mouse", 500));

        cart.showCart();
    }
}
