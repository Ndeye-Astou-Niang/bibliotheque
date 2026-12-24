package org.example.service;

import org.example.dao.AuteurDAO;

public class AuteurService {
    private final AuteurDAO auteurDAO;

    public AuteurService(AuteurDAO auteurDAO) {
        this.auteurDAO = auteurDAO;
    }
}
