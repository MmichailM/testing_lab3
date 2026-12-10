package org.example;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class ShoppingCart {
    private static final HashMap<String, Integer> promoCodes = new HashMap<>();

    static {
        promoCodes.put("STUDENT", 5);
        promoCodes.put("SALE15", 15);
        promoCodes.put("SECRETCODE14531861", 27);
    }

    private Map<Product, Integer> list;
    private String promoCode = null;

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

    public void applyPromoCode(String promo) {
        promo = promo.toUpperCase(Locale.ROOT);

        if (!promoCodes.containsKey(promo)) {
            throw new IllegalArgumentException("Недействительный промокод");
        }

        promoCode = promo;
    }

    public void removePromoCode() {
        promoCode = null;
    }

    public float calculatePrice() {
        float sum = 0.0f;

        for (Map.Entry<Product, Integer> pair : list.entrySet()) {
            sum += pair.getKey().getPrice() * pair.getValue();
        }

        if (promoCode != null) {
            int discount = promoCodes.get(promoCode);
            sum *= (100 - discount) / 100.0f;
        }

        return Math.round(sum * 100) / 100.0f;
    }

    public String getPromoCode() {
        return promoCode;
    }
}
