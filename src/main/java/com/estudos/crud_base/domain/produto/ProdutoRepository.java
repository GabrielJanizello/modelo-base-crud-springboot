package com.estudos.crud_base.domain.produto;

import org.springframework.stereotype.Repository;

import com.estudos.crud_base.core.repository.BaseRepository;

@Repository
public interface ProdutoRepository extends BaseRepository<Produto> {
    // o ENT que definimos basicamente "agora é Produto"
    //o spring data jpa entende isso e cria automaticamente o sql para a tabela tb_produtos
    //sim, vazio
    //graças ao extends BaseRepository<Produto> essa interface já ganhou save(), findbyid(), delete(), count()... 
    //se precisar de buscar especificas no futuro basta adicionar aqui
    //ex List<Produtos> findByNomeContaining(String nome);
}
