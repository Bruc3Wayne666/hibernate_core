package saberrin.dev.services;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Service;
import saberrin.dev.Profile;
import saberrin.dev.Student;
import saberrin.dev.TransactionHelper;

import java.util.List;

@Service
public class ProfileService {

    private final SessionFactory sessionFactory;

    private final TransactionHelper transactionHelper;

    public ProfileService(
            SessionFactory sessionFactory,
            TransactionHelper transactionHelper
    ) {
        this.sessionFactory = sessionFactory;
        this.transactionHelper = transactionHelper;
    }

    public Profile saveProfile(Profile profile) {
        return transactionHelper.executeInTransaction(session -> {
            session.persist(profile);
            return profile;
        });
    }

    public void deleteProfile(Long id) {
        transactionHelper.executeInTransaction(session -> {
            Profile profileForDelete = session.get(Profile.class, id);
            session.remove(profileForDelete);
        });
    }

    public Profile getById(Long id) {
        try (Session session = sessionFactory.openSession()) {
            return session.get(Profile.class, id);
        }
    }

    public List<Profile> findAll() {
        try (Session session = sessionFactory.openSession()) {
            return session
                    .createQuery("SELECT p from Profile p", Profile.class)
                    .list();
        }
    }

    public Profile updateProfile(Profile profile) {
        return transactionHelper.executeInTransaction(session -> {
            session.merge(profile);
            return profile;
        });
    }
}
