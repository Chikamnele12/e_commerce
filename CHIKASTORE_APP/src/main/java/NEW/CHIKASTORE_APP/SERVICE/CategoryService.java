package NEW.CHIKASTORE_APP.SERVICE;

import NEW.CHIKASTORE_APP.DTO.CategoryDTO;
import NEW.CHIKASTORE_APP.DTO.CategoryResponseDTO;

import java.util.List;

public interface CategoryService {
    CategoryResponseDTO createCategory(CategoryDTO categoryDTO);
    CategoryResponseDTO updateCategory(Long id, CategoryDTO categoryDTO);
    void deleteCategory(Long id);
    List<CategoryResponseDTO> getAllCategories();
    CategoryResponseDTO getCategoryById(Long id);
}
