package service;
import jakarta.persistence.*;
import model.Usuario;

public class ImplementacionUsuario {
    public static void insertar(Usuario u) {
        EntityManager em = EntityManagerAdmin.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(u);
            tx.commit();
        } catch (Exception e) {
            tx.rollback();
        } finally {
            em.close();
        }
    }
    public static void eliminar(int id) {
        EntityManager em = EntityManagerAdmin.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Usuario u = em.find(Usuario.class, id);
            if (u != null) {
                em.remove(u);
            }
            tx.commit();
        } catch (Exception e) {
            tx.rollback();
        } finally {
            em.close();
        }
    }
    public static void actualizar( Usuario u) {
        EntityManager em = EntityManagerAdmin.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Usuario u2 = em.find(Usuario.class, u.getId());
            if (u2 != null) {
                u2.setNombre(u.getNombre());
                u2.setApellido(u.getApellido());
                u2.setAvtivo(u.getAvtivo());
                em.merge(u2);
            }
        } catch (Exception e) {
            tx.rollback();
        } finally {
            em.close();
        }
    }
    public static Usuario buscarPorId(int id) {
        return EntityManagerAdmin.getEntityManager().find(Usuario.class, id);
    }
}
