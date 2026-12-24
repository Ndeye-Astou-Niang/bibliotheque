package org.example.repository;

import jakarta.persistence.EntityManager;
import org.example.config.JPAconfig;

import java.util.List;

public class GenericImplement<T,ID> implements GenericReposi<T,ID>{
    Class <T> entityClasse;
    public GenericImplement(Class<T> entityClasse){

        this.entityClasse = entityClasse;

    }


    @Override
    public void Save(T entity) {
        EntityManager em = JPAconfig.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(entity);
            em.getTransaction().commit();

        }catch (Exception e){
            if(em.getTransaction().isActive())
            {
                em.getTransaction().rollback();
            }
        }finally {
            em.close();
        }
    }

    @Override
    public void delite(T entity) {
        EntityManager em = JPAconfig.getEntityManager();
        try {
            em.getTransaction().begin();
            em.remove(entity);
            em.getTransaction().commit();

        }catch (Exception e){
            if(em.getTransaction().isActive())
            {
                em.getTransaction().rollback();
            }
        }finally {
            em.close();
        }
    }

    @Override
    public void update(T entity) {
        EntityManager em = JPAconfig.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(entity);
            em.getTransaction().commit();

        }catch (Exception e){
            if(em.getTransaction().isActive())
            {
                em.getTransaction().rollback();
            }
        }finally {
            em.close();
        }
    }

    @Override
    public T findbyId(Long id) {
        EntityManager em = JPAconfig.getEntityManager();
        return em.find(entityClasse,id);
    }

    @Override
    public List<T> findAll() {
        EntityManager em = JPAconfig.getEntityManager();
        String jpql = "select t from "+entityClasse.getSimpleName()+" t";
        return em.createNamedQuery(jpql,entityClasse).getResultList();
    }
}
