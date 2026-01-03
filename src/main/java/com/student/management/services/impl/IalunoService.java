package com.student.management.services.impl;

import com.student.management.models.aluno;
import com.student.management.models.nota;
import com.student.management.services.alunoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IalunoService implements alunoService {
    @Override
    public List<aluno> getstu_id() {
        return List.of();
    }

    @Override
    public void addNota(nota Nota) {

    }

    @Override
    public double CalculateAverage() {
        return 0;
    }
}
