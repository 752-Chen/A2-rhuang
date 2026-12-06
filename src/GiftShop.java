import java.util.ArrayList;
import java.util.List;

public class GiftShop {
    private final String shopId;
    private String shopName;
    private List<String> giftProducts;

    public GiftShop(String shopId, String shopName) {
        this.shopId = shopId;
        this.shopName = shopName;
        giftProducts = new ArrayList<>();
    }

    public void addGiftProduct(String productName) {
        giftProducts.add(productName);
        System.out.println("[GIFTSHOP-PRODUCT-ADD] add product: " + productName);
    }

    public void showAllProducts() {
        System.out.println("\n GiftShop [" + shopId + "] " + shopName + " product list ");
        for (String prod : giftProducts) {
            System.out.println(" > " + prod);
        }
    }

    public String getShopId() { 
        return shopId; 
    }

    public String getShopName() { 
        return shopName; 
    }

    @Override
    public String toString() {
        return "GiftShop{shopId='" + shopId + "', shopName:'" + shopName + "', total‑products:" + giftProducts.size() + "}";
    }
}
