package NEW.CHIKASTORE_APP.repo;

import NEW.CHIKASTORE_APP.Entity.Product;
import NEW.CHIKASTORE_APP.Entity.ProductStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByStatus(ProductStatus status);
}
