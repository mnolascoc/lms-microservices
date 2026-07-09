package com.tecsup.lms.payment.application.event;

import com.tecsup.lms.payment.domain.client.EnrollmentDetails;
import com.tecsup.lms.payment.domain.model.Payment;

public interface PaymentEventPublisher {

    void publishPaymentApproved(Payment payment, EnrollmentDetails enrollmentDetails);

    void publishPaymentRejected(Payment payment, EnrollmentDetails enrollmentDetails);
}
