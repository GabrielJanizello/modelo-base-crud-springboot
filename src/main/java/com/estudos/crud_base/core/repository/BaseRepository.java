package com.estudos.crud_base.core.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;
import com.estudos.crud_base.core.model.BaseEntity;

//essa interface define as regras de como acessar o banco de dados

@NoRepositoryBean
//importante para a arquitetura base
public interface BaseRepository<ENT extends BaseEntity> extends JpaRepository<ENT, Long> {

    // nenhum código aqui dentro
    // o jparepository já nos da save(), findById(), findAll(), delete(), count()...

}

//jparepository é a interface que contem dezenas de métodos prontos do banco de dados.

//NoRepositoryBean isso diz ao spring boot para nao tentar criar um objeto real dessa interface ao iniciar o programa. 
// se esquecer isso o programa vai falhar dizendo que não sabe qual tabela do banco usar para BaseRepository.


