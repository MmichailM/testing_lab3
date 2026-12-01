import javax.xml.crypto.dsig.keyinfo.KeyValue;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ShoppingCart {
    private Map<Product, Integer> list;

    public ShoppingCart() {
        this.list = new HashMap<>();
    }

    public void add(Product product, int count) {
        if (count < 0) {
            throw new IllegalArgumentException("Количество добавляемого товара должно быть положительным");
        }

        int newCount;

        if (list.containsKey(product)) {
            newCount = list.get(product) + count;
        }
        else {
            newCount = count;
        }

        if (newCount > product.getStock()) {
            throw new IllegalArgumentException("Недостаточно товаров на складе");
        }

        list.put(product, newCount);
    }

    public void delete(Product product, int count) {
        if (count < 0) {
            throw new IllegalArgumentException("Количество удаляемого товара должно быть положительным");
        }

        int newCount;

        if (list.containsKey(product)) {
            newCount = list.get(product) - count;
        }
        else {
            newCount = 0 - count;
        }

        if (newCount < 0) {
            throw new IllegalArgumentException("Количество удаляемого товара не должно превышать этого товара в корзине");
        }

        if (newCount == 0) {
            list.remove(product);
        }

        else {
            list.put(product, newCount);
        }
    }

    public float calculatePrice() {
        float sum = 0.0f;

        for (Map.Entry<Product, Integer> pair : list.entrySet()) {
            sum += pair.getKey().getPrice() * pair.getValue();
        }

        return sum;
    }
}
