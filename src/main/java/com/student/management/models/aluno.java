package com.student.management.models;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "aluno")
public class aluno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int stu_id;
    @Column(length = 100)
    @NotNull
    private String stu_nome;
    @NotNull
    private int stu_idade;
    @Column(length = 255)
    private String stu_disciplina;
    private BigDecimal stu_notas;

}
