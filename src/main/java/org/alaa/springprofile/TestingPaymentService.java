package org.alaa.springprofile;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("test")
public class TestingPaymentService implements PaymentService {
    @Override
    public String processPayment() {
        return "TEST: Payment Service processed successfully";
    }
}
