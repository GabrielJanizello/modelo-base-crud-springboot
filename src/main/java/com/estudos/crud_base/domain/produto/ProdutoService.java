package com.estudos.crud_base.domain.produto;

import org.springframework.stereotype.Service;
import com.estudos.crud_base.core.service.BaseService;

@Service
public class ProdutoService extends BaseService<Produto, ProdutoRepository> {
    //sim, vazio
    //ja herdamos listartodos(), buscarporid(), salvar(), deletar().
    //detalhando o extends aqui nesse caso, lembra da assinatura <ENT, REPO> ? ENT virou Produto e REPO virou ProdutoRepository.
    //agora o BaseService sabe exatamente qual repositorio usar para salvar qual entidade
    
    //se precisarmos de alguma validação especifica vamos sobrescrever o codigo:
    /*
    @Override
    public Produto salvar(Produto produto) {
        if (produto.getPreco() < 0) {
            throw new RuntimeException("Preço inválido!");
        }
        return super.salvar(produto); // Chama o método original da Base para salvar
    }
    */
    //detalhando a sobrescrita(override), o poder dessa arquitetura é que não fica preso, se o metodo salvar padrão nao servir para o produto 
    //voce cria um metodo salvar aqui dentro e o java usara esse e não o da base
    
}
