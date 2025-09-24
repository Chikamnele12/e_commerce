package NEW.CHIKASTORE_APP.CONT;

import NEW.CHIKASTORE_APP.Entity.PAYMENT.Payment;
import NEW.CHIKASTORE_APP.Entity.PAYMENT.PaymentDTO;
import NEW.CHIKASTORE_APP.SERVICE.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/make")
    public ResponseEntity<Payment> makePayment(@RequestBody PaymentDTO paymentDTO) {
        return ResponseEntity.ok(paymentService.makePayment(paymentDTO));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Payment> getPayment(@PathVariable Long id) {
        return ResponseEntity.ok(paymentService.getPaymentById(id));
    }
}
