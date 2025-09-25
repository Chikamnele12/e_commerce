package NEW.CHIKASTORE_APP.repo;

import NEW.CHIKASTORE_APP.Entity.Order;
import NEW.CHIKASTORE_APP.Entity.user.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUser(User user);
}
