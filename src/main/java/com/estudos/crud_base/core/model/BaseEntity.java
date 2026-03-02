package com.estudos.crud_base.core.model;

import java.io.Serializable;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Data;
//essa classe é o pai de todas as tabelas do sistema, garante que todos tenha um ID e siga o padrão do java

// --- CÓDIGO DA CLASSE ---
@Data
//ativa o lombok para gerar getters e setters
@MappedSuperclass
//dirá ao banco para não criar uma tabela BaseEntity,
//apenas pegar o campo dessa classe (id) e colocar nas tabelas das classes filhas como produto, cliente e etc..
public abstract class BaseEntity implements Serializable {
//escolha por abstract porque nunca vamos instanciar uma entidade base sozinha, ela só existe pra ser herdada.
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    // define que é chave primaria e diz ao postgre para usar estrategia serial de auto-incremento.

}



