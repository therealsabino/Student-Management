package com.student.management.models;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "professor")
public class professor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int prof_id;
    @Column(length = 100)
    @NotNull
    private String prof_nome;
    private int prof_idade;
    @Column(length = 255)
    private String prof_especialidade;

}
