ppackage com.example.shop.repository;

import com.example.shop.model.Product;

import java.util.List;
import java.util.Optional;

/**
 * The storage contract. * * No annotation: an interface is not a bean, because there is * nothing to instantiate. Only the implementing class is a bean. * * No bodies and no fields: this file says WHAT storage must be * able to do, and deliberately says nothing about HOW.
 */
public interface ProductRepository {
    List<Product> findAll();

    Optional<Product> findById(Long id);

    Product save(Product product);

    void delete(Long id);
}
