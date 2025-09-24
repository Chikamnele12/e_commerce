package NEW.CHIKASTORE_APP.SERVICE.seviceIMPL;

import NEW.CHIKASTORE_APP.Cartnew.Cart;
import NEW.CHIKASTORE_APP.Cartnew.CartItem;
import NEW.CHIKASTORE_APP.Cartnew.cartrepo.CartItemRepository;
import NEW.CHIKASTORE_APP.Cartnew.cartrepo.CartRepository;
import NEW.CHIKASTORE_APP.DTO.CartDTO;
import NEW.CHIKASTORE_APP.DTO.CartItemDTO;
import NEW.CHIKASTORE_APP.Entity.Product;
import NEW.CHIKASTORE_APP.SERVICE.CartService;
import NEW.CHIKASTORE_APP.repo.ProductRepository;
import NEW.CHIKASTORE_APP.repo.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service

public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    public CartServiceImpl(CartRepository cartRepository, CartItemRepository cartItemRepository, UserRepository userRepository, ProductRepository productRepository) {
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
    }

    @Override
    public CartDTO getCartByUser(Long userId) {
        NEW.CHIKASTORE_APP.Entity.user.User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Cart cart = cartRepository.findByUser(user)
                .orElseGet(() -> {
                    Cart newCart = new Cart();
                    newCart.setUser(user);
                    return cartRepository.save(newCart);
                });

        return convertToDTO(cart);
    }

    @Override
    public void addProductToCart(Long userId, Long productId, int quantity) {
        NEW.CHIKASTORE_APP.Entity.user.User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        Cart cart = cartRepository.findByUser(user)
                .orElseGet(() -> {
                    Cart newCart = new Cart();
                    newCart.setUser(user);
                    return cartRepository.save(newCart);
                });

        Optional<CartItem> existingItem = cart.getItems().stream()
                .filter(item -> item.getProduct().getId().equals(product.getId()))
                .findFirst();

        if (existingItem.isPresent()) {
            CartItem item = existingItem.get();
            item.setQuantity(item.getQuantity() + quantity);
            cartItemRepository.save(item);
        } else {
            CartItem newItem = new CartItem();
            newItem.setProduct(product);
            newItem.setQuantity(quantity);
            newItem.setCart(cart);
            cart.addItem(newItem);
            cartItemRepository.save(newItem);
        }

        cartRepository.save(cart);
    }

    @Override
    public void removeProductFromCart(Long userId, Long productId) {
        NEW.CHIKASTORE_APP.Entity.user.User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        cart.getItems().removeIf(item -> {
            if (item.getProduct().getId().equals(productId)) {
                cartItemRepository.delete(item);
                return true;
            }
            return false;
        });

        cartRepository.save(cart);
    }

    @Override
    public void clearCart(Long userId) {
        NEW.CHIKASTORE_APP.Entity.user.User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        cartItemRepository.deleteAll(cart.getItems());
        cart.getItems().clear();

        cartRepository.save(cart);
    }

    private CartDTO convertToDTO(Cart cart) {
        CartDTO dto = new CartDTO();
        dto.setCartId(cart.getId());
        dto.setUsername(cart.getUser().getUsername()); // Ensure your User entity has getUsername()

        List<CartItemDTO> itemDTOs = cart.getItems().stream().map(item -> {
            CartItemDTO itemDTO = new CartItemDTO();
            itemDTO.setProductId(item.getProduct().getId());
            itemDTO.setProductName(item.getProduct().getName());
            itemDTO.setPrice(item.getProduct().getPrice());
            itemDTO.setQuantity(item.getQuantity());
            itemDTO.setSubtotal(item.getProduct().getPrice() * item.getQuantity());
            return itemDTO;
        }).toList();

        dto.setItems(itemDTOs);
        dto.setTotalPrice(cart.getTotalPrice());

        return dto;
    }
}
