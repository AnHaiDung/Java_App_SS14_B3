package com.demo.ss14_b3.service;

import com.demo.ss14_b3.model.entity.Product;
import jakarta.persistence.LockModeType;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Scanner;
@Service
public class FlashSaleService {
    @Autowired
    private SessionFactory sessionFactory;

    public void buyProduct(Long productId, int purchaseQty) {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();

            Product product = session.find(Product.class, productId, LockModeType.PESSIMISTIC_WRITE);

            if (product == null) throw new Exception("Sản phẩm không tồn tại!");
            if (product.getStock() < purchaseQty) throw new RuntimeException("Hết hàng!");

            product.setStock(product.getStock() - purchaseQty);

            transaction.commit();
            System.out.println("Đặt hàng thành công!");

        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.err.println("Thông báo: " + e.getMessage());
        }
    }
}
