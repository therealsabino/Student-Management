package com.student.management.services.impl;

import com.student.management.models.pessoa;
import com.student.management.services.pessoaService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IpessoaService implements pessoaService {
    @Override
    public List<pessoa> getp_nome() {
        return List.of();
    }

    @Override
    public List<pessoa> getp_idade() {
        return List.of();
    }

    @Override
    public void addp_nome() {

    }

    @Override
    public void removep_nome() {

    }

    @Override
    public void addp_idade() {

    }

    @Override
    public void removep_idade() {

    }
}
