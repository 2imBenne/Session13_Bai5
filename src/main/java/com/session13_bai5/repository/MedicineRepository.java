package com.session13_bai5.repository;

import com.session13_bai5.model.Medicine;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class MedicineRepository {

    @Autowired
    private SessionFactory sessionFactory;

    public List<Medicine> findAll() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("from Medicine", Medicine.class).list();
        }
    }

    public Medicine findById(Long id) {
        try (Session session = sessionFactory.openSession()) {
            return session.get(Medicine.class, id);
        }
    }

    public void save(Medicine medicine) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            session.persist(medicine);
            session.getTransaction().commit();
        }
    }
}
