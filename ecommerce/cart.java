import java.util.ArrayList;

public class cart {

    ArrayList<product> products = new ArrayList<>();

    public void addProduct(product p) {

        products.add(p);
    }

    public void showCart() {

        for(product p : products) {

            System.out.println(p);
        }
    }
}