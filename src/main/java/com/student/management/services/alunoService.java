package com.student.management.services;

import com.student.management.models.aluno;
import com.student.management.models.nota;

import java.math.BigDecimal;
import java.util.List;

public interface alunoService {

    List<aluno> getstu_id();
    void addNota(nota Nota);
    double CalculateAverage();
    void removenota(BigDecimal valor);


}
