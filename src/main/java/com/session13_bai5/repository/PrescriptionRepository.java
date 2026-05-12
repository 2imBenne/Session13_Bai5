package com.session13_bai5.repository;

import com.session13_bai5.model.Prescription;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PrescriptionRepository {

    @Autowired
    private SessionFactory sessionFactory;

    public List<Prescription> findAll() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("from Prescription", Prescription.class).list();
        }
    }

    public void save(Prescription prescription) {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            session.persist(prescription);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public List<Prescription> findByPatientCode(String patientCode) {
        try (Session session = sessionFactory.openSession()) {
            Query<Prescription> query = session.createQuery("from Prescription where patientCode like :patientCode", Prescription.class);
            query.setParameter("patientCode", "%" + patientCode + "%");
            return query.list();
        }
    }

    public Prescription findById(Long id) {
        try (Session session = sessionFactory.openSession()) {
            // Sử dụng JOIN FETCH để tránh LazyInitializationException khi xem chi tiết
            return session.createQuery("select p from Prescription p left join fetch p.details where p.id = :id", Prescription.class)
                    .setParameter("id", id)
                    .uniqueResult();
        }
    }
}
