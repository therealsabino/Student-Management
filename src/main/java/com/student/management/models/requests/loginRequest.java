package com.student.management.models.requests;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class loginRequest {
    @NotBlank(message = "Nome de usuário é obrigatório")
    @Column(length = 10, nullable = false)
    private String l_username;
    @Email(message = "Email inválido")
    @NotBlank(message = "Email é obrigatório")
    private String l_email;
    @NotBlank(message = "Senha é obrigatória")
    private String l_senha;
}
