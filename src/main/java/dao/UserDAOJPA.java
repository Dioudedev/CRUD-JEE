package dao;

import javax.persistence.*;
import model.User;
import java.util.List;

public class UserDAOJPA implements UserDAO {

    // Factory statique partagée
    private static final EntityManagerFactory EMF =
        Persistence.createEntityManagerFactory("crud-jee-pu");

    private EntityManager getEM() {
        return EMF.createEntityManager();
    }

    @Override
    public List<User> getAllUsers() {
        EntityManager em = getEM();
        List<User> users = em.createQuery("SELECT u FROM User u", User.class)
                             .getResultList();
        em.close();
        return users;
    }

    @Override
    public User getUserById(int id) {
        EntityManager em = getEM();
        User user = em.find(User.class, id);
        em.close();
        return user;
    }

    @Override
    public void addUser(User user) {
        EntityManager em = getEM();
        em.getTransaction().begin();
        em.persist(user);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public void updateUser(User user) {
        EntityManager em = getEM();
        em.getTransaction().begin();
        em.merge(user);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public void deleteUser(int id) {
        EntityManager em = getEM();
        em.getTransaction().begin();
        User user = em.find(User.class, id);
        if (user != null) em.remove(user);
        em.getTransaction().commit();
        em.close();
    }
}
