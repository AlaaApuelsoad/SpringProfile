package org.alaa.springprofile;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("prod")
public class ProdPaymentService implements PaymentService {
    @Override
    public String processPayment() {
        return "PROD: Payment Service processed successfully";
    }
}
