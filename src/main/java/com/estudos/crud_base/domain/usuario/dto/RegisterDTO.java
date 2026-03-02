package com.estudos.crud_base.domain.usuario.dto;

/*O DTO de Registro (O que recebemos)
este é o formulario para criar uma conta nova. Além de login e senha nós pedimos qual será a role (perfil) da pessoa (ex: "ADMIN" ou "USER").*/

/**
 * Este DTO recebe os 3 dados essenciais para cadastrar alguém no banco de dados.
 * Futuramente se quisermos pedir o e-mail ou nome completo no cadastro é só adicionar os campos aqui.
 */
public record RegisterDTO(String login, String password, String role) {
    
}
