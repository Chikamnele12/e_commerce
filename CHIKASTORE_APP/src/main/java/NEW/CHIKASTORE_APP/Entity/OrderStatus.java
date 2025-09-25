package NEW.CHIKASTORE_APP.Entity;

public enum OrderStatus {
    PENDING,        // Order created but not processed yet
    PROCESSING,     // Being prepared
    SHIPPED,        // Shipped to customer
    DELIVERED,      // Delivered successfully
    CANCELLED       // Cancelled by user/admin
}
