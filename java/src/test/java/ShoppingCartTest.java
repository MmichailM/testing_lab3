import org.example.Product;
import org.example.ShoppingCart;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

public class ShoppingCartTest {

    @Test
    void testConstructor() {
        ShoppingCart shoppingCart = new ShoppingCart();

        assertEquals(0.0f, shoppingCart.calculatePrice());
    }

    @ParameterizedTest
    @CsvSource({
            "prod_102, Смартфон, 18000, 15, 10",
            "prod_110, Ноутбук, 77000, 10, 4",
            "prod_111, Монитор, 22000, 14, 7"
    })
    void testSimpleAdd(String id, String name, float price,
                       int stock, int count) {

        Product product = new Product(id, name, price, stock);

        ShoppingCart shoppingCart = new ShoppingCart();
        shoppingCart.add(product, count);

        assertEquals(price * count, shoppingCart.calculatePrice(), 0.01f);
    }

    @ParameterizedTest
    @CsvSource({
            "prod_102, Смартфон, 18000, 15, 10, 3",
            "prod_110, Ноутбук, 77000, 10, 4, 6",
            "prod_111, Монитор, 22000, 14, 7, 3"
    })
    void testAddToExisted(String id, String name, float price,
                          int stock, int count1, int count2) {

        Product product = new Product(id, name, price, stock);

        ShoppingCart shoppingCart = new ShoppingCart();
        shoppingCart.add(product, count1);
        shoppingCart.add(product, count2);

        assertEquals(price * (count1 + count2),
                shoppingCart.calculatePrice(), 0.01f);
    }

    @ParameterizedTest
    @ValueSource(ints = {-10, -2, -1})
    void testAddImpossible(int count) {
        Product product = new Product("id", "name", 15000, 3);

        ShoppingCart shoppingCart = new ShoppingCart();

        assertThrows(IllegalArgumentException.class,
                () -> shoppingCart.add(product, count));
    }

    @ParameterizedTest
    @CsvSource({
            "prod_102, Смартфон, 18000, 15, 16",
            "prod_110, Ноутбук, 77000, 10, 11",
            "prod_111, Монитор, 22000, 14, 17"
    })
    void testAddMoreThanHave(String id, String name, float price,
                             int stock, int count) {

        Product product = new Product(id, name, price, stock);

        ShoppingCart shoppingCart = new ShoppingCart();

        assertThrows(IllegalArgumentException.class,
                () -> shoppingCart.add(product, count));
    }

    @ParameterizedTest
    @CsvSource({
            "prod_102, Смартфон, 18000, 15, 4, 3",
            "prod_110, Ноутбук, 77000, 10, 7, 2",
            "prod_111, Монитор, 22000, 14, 5, 3"
    })
    void testSimpleDelete(String id, String name, float price,
                          int stock, int countAdd, int countDelete) {

        Product product = new Product(id, name, price, stock);

        ShoppingCart shoppingCart = new ShoppingCart();
        shoppingCart.add(product, countAdd);
        shoppingCart.delete(product, countDelete);

        assertEquals(price * (countAdd - countDelete),
                shoppingCart.calculatePrice(), 0.01f);
    }

    @ParameterizedTest
    @CsvSource({
            "prod_102, Смартфон, 18000, 15, 4",
            "prod_110, Ноутбук, 77000, 10, 7",
            "prod_111, Монитор, 22000, 14, 5"
    })
    void testDeleteAll(String id, String name, float price,
                       int stock, int count) {

        Product product = new Product(id, name, price, stock);

        ShoppingCart shoppingCart = new ShoppingCart();
        shoppingCart.add(product, count);
        shoppingCart.delete(product, count);

        assertEquals(0.0f, shoppingCart.calculatePrice());
    }

    @ParameterizedTest
    @ValueSource(ints = {-10, -2, -1})
    void testDeleteImpossible(int count) {
        Product product = new Product("id", "name", 15000, 13);

        ShoppingCart shoppingCart = new ShoppingCart();
        shoppingCart.add(product, 10);

        assertThrows(IllegalArgumentException.class,
                () -> shoppingCart.delete(product, count));
    }

    @ParameterizedTest
    @CsvSource({
            "prod_102, Смартфон, 18000, 15, 4",
            "prod_110, Ноутбук, 77000, 10, 7",
            "prod_111, Монитор, 22000, 14, 5"
    })
    void testDeleteMoreThanHave(String id, String name, float price,
                                int stock, int count) {

        Product product = new Product(id, name, price, stock);

        ShoppingCart shoppingCart = new ShoppingCart();
        shoppingCart.add(product, count);

        assertThrows(IllegalArgumentException.class,
                () -> shoppingCart.delete(product, count + 1));
    }

    @Test
    void testCalculatePrice() {
        ShoppingCart shoppingCart = new ShoppingCart();

        Product smartphone = new Product("prod_102", "Смартфон", 18000, 15);
        Product laptop = new Product("prod_110", "Ноутбук", 77000, 10);
        Product mouse = new Product("prod_113", "Компьютерная мышь", 3500, 16);

        shoppingCart.add(smartphone, 4);
        shoppingCart.add(laptop, 7);
        shoppingCart.add(mouse, 3);

        float expected = 18000 * 4 + 77000 * 7 + 3500 * 3;

        assertEquals(expected, shoppingCart.calculatePrice(), 0.01f);
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "STUDENT",
            "SALE15",
            "SECRETCODE14531861",
            "student"
    })
    void testApplyCorrectPromo(String promo) {
        ShoppingCart shoppingCart = new ShoppingCart();
        shoppingCart.applyPromoCode(promo);

        assertEquals(promo.toUpperCase(), shoppingCart.getPromoCode());
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "daddasda",
            "dasdas"
    })
    void testApplyIncorrectPromo(String promo) {
        ShoppingCart shoppingCart = new ShoppingCart();

        assertThrows(IllegalArgumentException.class,
                () -> shoppingCart.applyPromoCode(promo));
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "STUDENT",
            "SALE15",
            "SECRETCODE14531861",
            "student"
    })
    void testRemovePromo(String promo) {
        ShoppingCart shoppingCart = new ShoppingCart();
        shoppingCart.applyPromoCode(promo);
        shoppingCart.removePromoCode();

        assertNull(shoppingCart.getPromoCode());
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "STUDENT",
            "SALE15",
            "SECRETCODE14531861"
    })
    void testPromoApplied(String promo) {
        ShoppingCart shoppingCart = new ShoppingCart();

        Product product = new Product("id", "name", 1000, 10);
        shoppingCart.add(product, 2);

        float priceWithoutPromo = shoppingCart.calculatePrice();
        shoppingCart.applyPromoCode(promo);

        assertEquals(
                priceWithoutPromo * (100 - getDiscount(promo)) / 100.0f,
                shoppingCart.calculatePrice(),
                0.01f
        );
    }

    private int getDiscount(String promo) {
        return switch (promo) {
            case "STUDENT" -> 5;
            case "SALE15" -> 15;
            case "SECRETCODE14531861" -> 27;
            default -> throw new IllegalArgumentException();
        };
    }
}