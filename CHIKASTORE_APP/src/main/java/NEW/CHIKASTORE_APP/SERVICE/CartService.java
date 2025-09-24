package NEW.CHIKASTORE_APP.SERVICE;

import NEW.CHIKASTORE_APP.DTO.CartDTO;

public interface CartService {
    CartDTO getCartByUser(Long userId);
    void addProductToCart(Long userId, Long productId, int quantity);
    void removeProductFromCart(Long userId, Long productId);
    void clearCart(Long userId);
}
