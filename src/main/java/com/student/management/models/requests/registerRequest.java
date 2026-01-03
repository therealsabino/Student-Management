package com.student.management.models.requests;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class registerRequest {
    @Column(length = 100, nullable = false)
    @NotBlank(message = "Primeiro nome é obrigatório")
    private String r_nome;
    @Column(length = 100, nullable = false)
    @NotBlank(message = "Apelido é obrigatório")
    private String r_apelido;
    @Email(message = "Email inválido")
    @NotBlank(message = "Email é obrigatório")
    @Column(length = 150, nullable = false, unique = true)
    private String r_email;
    @NotBlank(message = "Senha é obrigatória")
    @Size(min = 8, message = "Senha deve ter no mínimo 8 caracteres")
    private String r_senha;

}
