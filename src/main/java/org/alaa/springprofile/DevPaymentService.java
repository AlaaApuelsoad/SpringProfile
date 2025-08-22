package org.alaa.springprofile;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("dev")
public class DevPaymentService implements PaymentService {


    @Override
    public String processPayment() {
        return "DEV: Payment Service processed successfully";
    }
}
