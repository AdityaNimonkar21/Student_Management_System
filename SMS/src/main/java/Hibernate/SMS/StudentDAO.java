package Hibernate.SMS;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class StudentDAO {
    private static final SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();

    static {
        // Ensure factory is closed on JVM shutdown
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            if (factory != null && !factory.isClosed()) factory.close();
        }));
    }

    public static int addStudent(Student s) {
        Transaction tx = null;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();
            session.persist(s);
            tx.commit();
            return s.getId();
        } catch (Exception e) {
            if (tx != null && tx.getStatus().canRollback()) tx.rollback();
            e.printStackTrace();
            return -1;
        }
    }

    public static Student getStudent(int id) {
        try (Session session = factory.openSession()) {
            return session.get(Student.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static boolean deleteStudent(int id) {
        Transaction tx = null;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();
            Student s = session.get(Student.class, id);
            if (s == null) {
                tx.commit();
                return false;
            }
            session.remove(s);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null && tx.getStatus().canRollback()) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }

    public static boolean updateStudent(Student updated) {
        Transaction tx = null;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();
            Student existing = session.get(Student.class, updated.getId());
            if (existing == null) {
                tx.commit();
                return false;
            }
            existing.setName(updated.getName());
            existing.setCgpa(updated.getCgpa());
            existing.setGender(updated.getGender());
            existing.setEmail(updated.getEmail());
            session.merge(existing);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null && tx.getStatus().canRollback()) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }

}