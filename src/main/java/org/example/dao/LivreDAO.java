package org.example.dao;

import jakarta.persistence.EntityManager;
import org.example.config.JPAconfig;
import org.example.modele.Livre;
import org.example.repository.GenericImplement;

import java.util.List;

public class LivreDAO extends GenericImplement<Livre,Long> {

    public LivreDAO(Class<Livre> entityClasse) {
        super(entityClasse);
    }
    public List<Livre> findAll2() {
        EntityManager em = JPAconfig.getEntityManager();
        return  em.createNamedQuery("livre.getAll",Livre.class).getResultList();
    }
}
