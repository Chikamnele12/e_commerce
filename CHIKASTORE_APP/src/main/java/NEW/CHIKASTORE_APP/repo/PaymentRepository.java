package NEW.CHIKASTORE_APP.repo;


import NEW.CHIKASTORE_APP.Entity.PAYMENT.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}
