package com.student.management.services;

import com.student.management.models.pessoa;

import java.util.List;

public interface pessoaService {

    List<pessoa> getp_nome();
    List<pessoa> getp_idade();
    void addp_nome();
    void removep_nome();
    void addp_idade();
    void removep_idade();
}
