package org.example.dao;

import org.example.modele.Auteur;
import org.example.repository.GenericImplement;

public class AuteurDAO extends GenericImplement<Auteur,Long> {
    public AuteurDAO(Class<Auteur> entityClasse) {
        super(entityClasse);
    }
}
