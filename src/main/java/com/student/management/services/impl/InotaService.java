package com.student.management.services.impl;

import com.student.management.models.nota;
import com.student.management.services.notaService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InotaService implements notaService {
    @Override
    public List<nota> getvalor() {
        return List.of();
    }

    @Override
    public void addvalor() {

    }

    @Override
    public void removevalor() {

    }
}
