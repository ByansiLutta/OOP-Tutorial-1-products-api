package uk.ac.westminster.products_api;


import com.example.shop.model.Product;
import com.example.shop.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
public class ProductController {

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products")
    public List<Product> getAll() {
        return productService.findAll();
    }

    @GetMapping("/products/{id}")
    public Product getById(@PathVariable Long id) {
        return productService.findById(id);
    }

    @PostMapping("/products")
    public ResponseEntity<Product> create(@RequestBody DigitalProduct product) {
        Product saved = productService.addProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }
}
//    @GetMapping("/products")
//    public List<Product> getAllProducts() {
//        return productService.getAllProducts();
//    }
//
//    @GetMapping("/products/{id}")
//    public Product getProductById(@PathVariable Long id) {
//        return productService.getProductById(id).orElse(null);
//    }
//
//    @PostMapping("/products")
//    public Product addProduct(@RequestBody DigitalProduct product) {
//        return productService.addProduct(product);
//    }
//
//    @PostMapping("/products")
//    public Product addProduct(@RequestBody Product product) {
//        return productService.addProduct(product);
//    }
//
//    @DeleteMapping("/products/{id}")
//    public void deleteProduct(@PathVariable Long id) {
//        productService.deleteProduct(id);
//    }
//    @GetMapping("/products/search")
//    public List<Product> search(@RequestParam String name) {
//        return productService.findByName(name);
//    }
//}
//   public List<Product> getAllProducts() {
// return new ArrayList<>(products.values());
//  }
//public Optional<Product> getProductById(Long id) {
//    return Optional.ofNullable(products.get(id));
//}
//        product.setId(nextId++);
//            products.put(product.getId(), product);
//        return product;
//    public List<Product> findByName(String name) {
//        return products.values().stream()
//                .filter(p -> p.getName().contains(name))
//                .toList();
//    }