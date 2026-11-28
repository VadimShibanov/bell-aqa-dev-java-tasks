package basket_impl.basket_impl_basic;

public class Main {
    public static void main(String[] args) {
        Basket basket = new BasketImplBasic();

        String oranges = "Orange";
        basket.addProduct(oranges, 100);
        basket.addProduct(oranges, 200);

        System.out.println(basket.getProducts());
        System.out.println(basket.getProductQuantity(oranges));

        basket.updateProductQuantity(oranges, 0);
        System.out.println(basket.getProductQuantity(oranges));
        System.out.println(basket.getProducts());
    }
}
