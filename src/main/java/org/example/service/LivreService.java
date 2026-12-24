package org.example.service;

import org.example.dao.LivreDAO;

public class LivreService {
    private final LivreDAO livreDAO;

    public LivreService(LivreDAO livreDAO) {
        this.livreDAO = livreDAO;
    }
}
