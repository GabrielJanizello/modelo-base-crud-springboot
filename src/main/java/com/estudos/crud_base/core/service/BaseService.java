package com.estudos.crud_base.core.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import com.estudos.crud_base.core.model.BaseEntity;
import com.estudos.crud_base.core.repository.BaseRepository;
import jakarta.transaction.Transactional;

//aqui vamos apresentar dois tipo para essa classe funcionar: a entidade(ENT) e quem é o repositorio(REPO) que gerencia essa entidade.
public abstract class BaseService<ENT extends BaseEntity, REPO extends BaseRepository<ENT>> {

    //autowired pede ao spring para encontrar o repositorio correto e injetar aqui
    @Autowired
    protected REPO repositorio;
    //protected e não private para que as classes filhas(ex: ProdutoService) possam acessar esse repositório se precisarem fazer consultas específicas.

    public List<ENT> listarTodos() {
        return repositorio.findAll();
    }

    //Optional é uma caixa que pode ter algo dentro ou estar vazia pois é a forma segura de evitar o erro NullPointerException
    public Optional<ENT> buscarPorId(Long id) {
        return repositorio.findById(id);
    }

    //garante que a operação seja tudo ou nada, ou tudo da certo e é salvo no banco (commit) ou se der erro, nada é salvo (rollback)
    @Transactional
    public ENT salvar(ENT entidade) {
        return repositorio.save(entidade);
    }
    
    @Transactional 
    public void deletar(Long id) {
        //verificação de existencia para evitar erro genérico
        if (repositorio.existsById(id)) {
            repositorio.deleteById(id);
        } else {
            //em um projeto real provavelmente usariamos uma CustomException aqui
            throw new RuntimeException("ID não encontrado para deletar.");
        }
    }
}
