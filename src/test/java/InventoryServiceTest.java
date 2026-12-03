import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class InventoryServiceTest {

    @Test
    public void addProduct_withZeroPrice_throwsInvalidPriceException() {
        InventoryService service = new InventoryService();
        Product badProduct = new Product(1, "Phone", 0, 5);

        try {
            service.addProduct(badProduct);
            fail("Expected InvalidPriceException, but nothing was thrown");
        } catch (InvalidPriceException e) {
            // expected, test passes
        }
    }

    @Test
    public void getById_withMissingId_throwsProductNotFoundException() {
        InventoryService service = new InventoryService();

        try {
            service.getById(99);
            fail("Expected ProductNotFoundException, but nothing was thrown");
        } catch (ProductNotFoundException e) {
            // expected, test passes
        }
    }


    @Test
    public void getById_withExistingId_returnsProduct() {
        // Arrange
        InventoryService service = new InventoryService();
        Product phone = new Product(1, "Phone", 1000, 5);
        service.addProduct(phone);

        // Act
        Product result = service.getById(1);

        // Assert
        assertEquals("Phone", result.name());
        assertEquals(5, result.quantity());
    }
}