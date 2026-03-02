package com.estudos.crud_base.domain.usuario.dto;

/*O DTO de Resposta do Login (O que devolvemos)
Quando o login da certo, nós não devolvemos a senha do usuario nem os dados do banco. nós devolvemos apenas o "crachá" (o token JWT) para ele usar nas proximas requisiçoes. */

/**
 * Este DTO é usado para empacotar o token JWT gerado e enviá-lo de volta 
 * para o Postman (ou para o front-end) em formato JSON.
 * Vai ficar assim ex: { "token": "eyJhbGciOiJIUzI1NiIs..." }
 */
public record LoginResponseDTO(String token) {
    
}
