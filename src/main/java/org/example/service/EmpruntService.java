package org.example.service;

import org.example.dao.EmpruntDAO;

public class EmpruntService {
    private final EmpruntDAO empruntDAO;

    public EmpruntService(EmpruntDAO empruntDAO) {
        this.empruntDAO = empruntDAO;
    }
}
