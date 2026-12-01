import org.example.Product;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

public class ProductTest {

    @ParameterizedTest
    @CsvSource({
            "prod_102, Смартфон, 18000, 15",
            "prod_110, Ноутбук, 77000, 4",
            "prod_111, Монитор, 22000, 10"
    })
    void testConstructor(String id, String name, float price, int stock) {
        Product product = new Product(id, name, price, stock);

        assertEquals(stock, product.getStock());
    }

    @ParameterizedTest
    @ValueSource(floats = {-1000.0f, -1.0f})
    void testImpossiblePrice(float price) {
        assertThrows(IllegalArgumentException.class,
                () -> new Product("id", "name", price, 10));
    }

    @ParameterizedTest
    @ValueSource(ints = {-10, -5, -1})
    void testImpossibleStock(int stock) {
        assertThrows(IllegalArgumentException.class,
                () -> new Product("id", "name", 15000, stock));
    }

    @Test
    void testZeroStock() {
        Product product = new Product("id", "name", 15000, 0);

        assertEquals(0, product.getStock());
    }

    @Test
    void testZeroPrice() {
        assertDoesNotThrow(() ->
                new Product("id", "name", 0, 10));
    }
}