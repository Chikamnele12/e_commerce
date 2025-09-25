package NEW.CHIKASTORE_APP.SERVICE;


import NEW.CHIKASTORE_APP.DTO.OrderDTO;
import NEW.CHIKASTORE_APP.Entity.Order;

import java.util.List;

public interface OrderService {
    Order placeOrder(OrderDTO orderDTO);
    Order getOrderById(Long id);
    List<Order> getOrdersByUser(Long userId);
    Order updateOrderStatus(Long orderId, String status);
}
