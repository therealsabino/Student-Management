package com.student.management.services.impl;

import com.student.management.models.disciplina;
import com.student.management.services.disciplinaService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IdisciplinaService implements disciplinaService {
    @Override
    public List<disciplina> getd_nome() {
        return List.of();
    }

    @Override
    public void adddisciplina(disciplina Disciplina) {

    } 

    @Override
    public void removedsiciplina(disciplina Disciplina) {

    }
}
