package com.bsit.codegeneration.repository;

import org.jdbi.v3.core.Jdbi;
import java.util.*;
import com.bsit.codegeneration.dao.PaymentDao;
import com.bsit.codegeneration.record.Payment;

public class PaymentRepository {

    private final Jdbi jdbi;

    public PaymentRepository(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    public List<Payment> getAllPayments() {
        return jdbi.withExtension(PaymentDao.class, paymentdao -> paymentdao.findAll());
    }

    public Optional<Payment> getPaymentById(java.time.LocalDateTime id) {
        return jdbi.withExtension(PaymentDao.class, dao -> dao.findById(id));
    }

    public java.time.LocalDateTime createPayment(Payment entity) {
        return jdbi.withExtension(PaymentDao.class, dao -> dao.insert(entity));
    }

    public int updatePayment(Payment entity) {
        return jdbi.withExtension(PaymentDao.class, dao -> dao.update(entity));
    }

    public void deletePayment(java.time.LocalDateTime id) {
        jdbi.useExtension(PaymentDao.class, dao -> dao.delete(id));
    }
}
