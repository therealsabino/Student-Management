package com.student.management.services;

import com.student.management.models.disciplina;

import java.util.List;

public interface disciplinaService {

    List<disciplina> getd_nome();
    void adddisciplina(disciplina Disciplina);
    void removedsiciplina(disciplina Disciplina);

}
