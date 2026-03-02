package com.estudos.crud_base.domain.usuario.dto;

/*O DTO de Login (O que recebemos)
este é o formulario que o usuario preenche para tentar entrar no sistema. Ele só precisa nos mandar o login e a senha.*/

/**
 * Um 'record' em Java é uma classe especial feita para carregar dados.
 * Ele automaticamente cria os métodos getLogin(), getPassword() e um construtor com os dois campos.
 * É perfeito para DTOs porque os dados não mudam depois de criados (são imutáveis).
 */
public record AuthenticationDTO(String login, String password) {
    //fica vazio mesmo, o java faz a magica por baixo dos panos
}

