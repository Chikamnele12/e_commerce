package NEW.CHIKASTORE_APP.SERVICE;

import NEW.CHIKASTORE_APP.DTO.ProductDTO;
import NEW.CHIKASTORE_APP.DTO.ProductResponseDTO;

import java.util.List;

public interface ProductService {
    ProductResponseDTO createProduct(ProductDTO productDTO);
    ProductResponseDTO updateProduct(Long id, ProductDTO productDTO);
    void deleteProduct(Long id);
    List<ProductResponseDTO> getAllProducts();
    ProductResponseDTO getProductById(Long id);
}
