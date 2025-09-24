package NEW.CHIKASTORE_APP.SERVICE.seviceIMPL;

import NEW.CHIKASTORE_APP.Cartnew.Cart;
import NEW.CHIKASTORE_APP.Cartnew.cartrepo.CartRepository;
import NEW.CHIKASTORE_APP.Entity.PAYMENT.Payment;
import NEW.CHIKASTORE_APP.Entity.PAYMENT.PaymentDTO;
import NEW.CHIKASTORE_APP.Entity.user.User;
import NEW.CHIKASTORE_APP.Exception.ResourceNotFoundException;
import NEW.CHIKASTORE_APP.SERVICE.PaymentService;
import NEW.CHIKASTORE_APP.repo.PaymentRepository;
import NEW.CHIKASTORE_APP.repo.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final UserRepository userRepository;
    private final CartRepository cartRepository;
    private PaymentDTO paymentDTO;

    public PaymentServiceImpl(PaymentRepository paymentRepository, UserRepository userRepository, CartRepository cartRepository) {
        this.paymentRepository = paymentRepository;
        this.userRepository = userRepository;
        this.cartRepository = cartRepository;
    }

    @Override
    public Payment makePayment(PaymentDTO paymentDTO) {
        this.paymentDTO = paymentDTO;
        User user = userRepository.findById(paymentDTO.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Cart cart = cartRepository.findById(paymentDTO.getCartId())
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found"));

        if (cart.getItems() == null || cart.getItems().isEmpty()) {
            throw new IllegalStateException("Cart is empty, cannot process payment");
        }

        // Calculate total amount
        double totalAmount = cart.getItems().stream()
                .mapToDouble(item -> item.getProduct().getPrice() * item.getQuantity())
                .sum();

        Payment payment = new Payment();
        payment.setUser(user);
        payment.setCart(cart);
        payment.setPaymentMethod(paymentDTO.getPaymentMethod());
        payment.setTotalAmount(totalAmount);
        payment.setStatus("COMPLETED"); // Set to COMPLETED for now

        return paymentRepository.save(payment);
    }


    @Override
    public Payment getPaymentById(Long id) {
        return paymentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found"));
    }
}
