package NEW.CHIKASTORE_APP.Cartnew.cartrepo;


import NEW.CHIKASTORE_APP.Cartnew.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
}
