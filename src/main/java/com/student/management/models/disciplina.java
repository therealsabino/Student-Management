package com.student.management.models;


import jakarta.persistence.Column;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "disciplina")
public class disciplina {
    @Column(length = 100, nullable = false)
    private String d_nome;
    @Column(length = 255, nullable = false)
    private String d_especialidade;
}
