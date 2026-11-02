package uk.ac.westminster.products_api;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {
    @Mock
    private ProductRepository repository;
    @InjectMocks
    private ProductService service;
    private final Product ebook = new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);

    @Test
    void shouldReturnProductById() {
        when(repository.findById(1L)).thenReturn(Optional.of(ebook));
        Product result = service.findById(1L);
        assertEquals("E-book", result.getName());
        assertEquals(9.99, result.getPrice(), 0.001);
    }

    @Test
    void shouldThrowExceptionWhenProductNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(ProductNotFoundException.class, () -> service.findById(99L));
    }

    @Mock
    private ProductRepository repository;

    @InjectMocks
    private ProductService service;

    private final Product ebook =
            new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);
    private final Product monitor =
            new PhysicalProduct(2L, "Monitor", 249.99, 5.4, "60x40");

    @Test
    void shouldReturnAllProducts() {
        // TODO Arrange: when(repository.findAll()).thenReturn(...);
        // TODO Act: List<Product> result = service.findAll();
        // TODO Assert: size is 2, first name is "E-book"
    }
}
//          @Test void shouldReturnProductById() {
//        // TODO: the mock returns Optional.of(ebook) for id 1
//    }
//          @Test void shouldThrowExceptionWhenProductNotFound() {
//        // TODO: the mock returns Optional.empty() for id 99
//        // TODO: assertThrows(ProductNotFoundException.class, () -> ...);
//    }
////
//    @Test
//    void shouldSaveNewProduct() {
//        Product notes = new DigitalProduct(null, "Course notes", 4.99, "/dl/2", 1.1);
//        when(repository.save(notes)).thenReturn(notes);
//        Product result = service.addProduct(notes);
//        verify(repository).save(notes);
//        assertEquals("Course notes", result.getName());
//    }
//
//    @Test
//    void shouldNotDeleteWhenProductMissing() {
//        when(repository.findById(99L)).thenReturn(Optional.empty());
//        assertThrows(ProductNotFoundException.class, () -> service.deleteProduct(99L));
//        verify(repository, never()).delete(any());
//    }
//}