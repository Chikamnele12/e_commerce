package NEW.CHIKASTORE_APP.Cartnew.cartrepo;

import NEW.CHIKASTORE_APP.Cartnew.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {
    Optional<Cart> findByUser(NEW.CHIKASTORE_APP.Entity.user.User user);
}
