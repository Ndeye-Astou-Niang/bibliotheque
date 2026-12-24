package org.example.dao;

import org.example.modele.Emprunt;
import org.example.repository.GenericImplement;

public class EmpruntDAO extends GenericImplement <Emprunt,Long> {

    public EmpruntDAO(Class<Emprunt> entityClasse) {
        super(entityClasse);
    }
}
