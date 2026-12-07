import java.util.ArrayList;
import java.util.List;

/**
 * PROG2004 Object-Oriented Programming - Assessment 2
 * Theme park attraction and visitor management system.
 *
 * Author: Ruochen Huang
 * Student ID: 25258761
 *
 * Extra feature class: a souvenir gift shop that keeps a list of products.
 * An ArrayList is used because products are added dynamically and displayed
 * in insertion order.
 */
public class GiftShop {
    /** Unique identifier of the gift shop */
    private final String shopId;
    /** Gift shop display name */
    private String shopName;
    /** List of souvenir product names currently sold */
    private List<String> giftProducts;

    /**
     * Constructs a GiftShop with an empty product list.
     *
     * @param shopId unique shop ID
     * @param shopName gift shop display name
     */
    public GiftShop(String shopId, String shopName) {
        this.shopId = shopId;
        this.shopName = shopName;
        giftProducts = new ArrayList<>();
    }

    /**
     * Adds a souvenir product to the shop's product list.
     *
     * @param productName name of the product to add
     */
    public void addGiftProduct(String productName) {
        giftProducts.add(productName);
        System.out.println("[GIFTSHOP-PRODUCT-ADD] add product: " + productName);
    }

    // Prints all souvenir products sold by the shop. 
    public void showAllProducts() {
        System.out.println("\n GiftShop [" + shopId + "] " + shopName + " product list ");
        for (String prod : giftProducts) {
            System.out.println(" > " + prod);
        }
    }

    // @return the gift shop's unique ID/
    public String getShopId() {
        return shopId;
    }

    // @return the gift shop's display name /
    public String getShopName() {
        return shopName;
    }

    /**
     * Returns a readable one-line summary of the gift shop for console output.
     *
     * @return a string containing the shop ID, name and product count
     */
    @Override
    public String toString() {
        return "GiftShop{shopId='" + shopId + "', shopName:'" + shopName + "', total-products:" + giftProducts.size() + "}";
    }
}
