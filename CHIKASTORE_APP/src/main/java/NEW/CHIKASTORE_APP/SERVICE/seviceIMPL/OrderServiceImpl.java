package NEW.CHIKASTORE_APP.SERVICE.seviceIMPL;

import NEW.CHIKASTORE_APP.Cartnew.Cart;
import NEW.CHIKASTORE_APP.Cartnew.CartItem;
import NEW.CHIKASTORE_APP.Cartnew.cartrepo.CartRepository;
import NEW.CHIKASTORE_APP.DTO.OrderDTO;
import NEW.CHIKASTORE_APP.Entity.Order;
import NEW.CHIKASTORE_APP.Entity.OrderItem;
import NEW.CHIKASTORE_APP.Entity.OrderStatus;
import NEW.CHIKASTORE_APP.Entity.PAYMENT.Payment;
import NEW.CHIKASTORE_APP.Entity.user.User;
import NEW.CHIKASTORE_APP.Exception.ResourceNotFoundException;
import NEW.CHIKASTORE_APP.SERVICE.OrderService;
import NEW.CHIKASTORE_APP.repo.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final PaymentRepository paymentRepository;
    private final UserRepository userRepository;

    public OrderServiceImpl(OrderRepository orderRepository, CartRepository cartRepository,
                            PaymentRepository paymentRepository, UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.cartRepository = cartRepository;
        this.paymentRepository = paymentRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    @Override
    public Order placeOrder(OrderDTO orderDTO) {
        // 1. Get Cart
        Cart cart = cartRepository.findById(orderDTO.getCartId())
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found"));

        if (cart.getItems().isEmpty()) {
            throw new IllegalStateException("Cart is empty. Cannot place order.");
        }

        // 2. Get Payment
        Payment payment = paymentRepository.findById(orderDTO.getPaymentId())
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found"));

        // 3. Create Order
        Order order = new Order();
        order.setUser(cart.getUser());
        order.setPayment(payment);
        order.setStatus(OrderStatus.PENDING);

        double total = 0.0;
        for (CartItem cartItem : cart.getItems()) {
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(cartItem.getProduct());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPrice(cartItem.getProduct().getPrice());
            total += cartItem.getProduct().getPrice() * cartItem.getQuantity();
            order.getItems().add(orderItem);
        }

        order.setTotalAmount(total);

        // 4. Clear cart after placing order
        cart.getItems().clear();
        cartRepository.save(cart);

        return orderRepository.save(order);
    }


    @Override
    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with ID: " + id));
    }

    @Override
    public List<Order> getOrdersByUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return orderRepository.findByUser(user);
    }

    @Override
    public Order updateOrderStatus(Long orderId, String status) {
        Order order = getOrderById(orderId);
        order.setStatus(OrderStatus.valueOf(status.toUpperCase()));
        return orderRepository.save(order);
    }
}
