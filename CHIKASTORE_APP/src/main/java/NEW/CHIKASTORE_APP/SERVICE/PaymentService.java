package NEW.CHIKASTORE_APP.SERVICE;


import NEW.CHIKASTORE_APP.Entity.PAYMENT.Payment;
import NEW.CHIKASTORE_APP.Entity.PAYMENT.PaymentDTO;

public interface PaymentService {
    Payment makePayment(PaymentDTO paymentDTO);
    Payment getPaymentById(Long id);
}
