package com.estudos.crud_base.domain.produto;

import com.estudos.crud_base.core.model.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data; //gera getters/setters
import lombok.EqualsAndHashCode;

@Entity
@Data
@Table(name = "tb_produtos") // define o nome da tabela no banco
@EqualsAndHashCode(callSuper = true) //o lombok gera metodos para comparar se dois objetos sao iguais (equals)
//o callSuper = true diz, ao comparar dois produtos, verifique tambem se o id (que esta na classe pai BaseEntity) é igual
//se esquecer isso dois produtos com ids diferentes mas mesmo nome poderiam ser considerado iguais pelo java e causaria bugs
public class Produto extends BaseEntity {
    //extends Base entity, essa é a chave, ao fazer isso o produto ganha automaticamente o campo id. sem isso o jpa relamaria que a entidade não tem id
    //o id ja foi herdado do BaseEntity então não precisa declarar de novo
    private String nome;
    private Double preco;
    private Integer quantidadeEstoque;
}

//Aqui é um exemplo de como ficaria em projetos futuros, 
// dentro de domain/produtos/
// /Produto.java
// /ProdutoController.java
// /ProdutoRepository.java
// /ProdutoService.java 
