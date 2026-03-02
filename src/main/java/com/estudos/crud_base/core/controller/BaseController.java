package com.estudos.crud_base.core.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.estudos.crud_base.core.model.BaseEntity;
import com.estudos.crud_base.core.repository.BaseRepository;
import com.estudos.crud_base.core.service.BaseService;

//a porta de entrada da api, recebe json e devolve json.
public  abstract class BaseController<ENT extends BaseEntity, REPO extends BaseRepository<ENT>, SERV extends BaseService<ENT, REPO>> {
    
    //ResponseEntity é o envelope da resposta HTTP, com ele controlamos o Status Code (ex: 200 ok, 202 not found, etc) e o corpo/os dados json
    //os @GetMapping e @PostMapping vão mapear as rotas da url para os métodos
    //@PathVariable pega o valor da url, ex: /produtos/10 irá pegar o 10.
    //@RequestBody pega o json enviado pelo postman e transforma em objeto java (ENT)

    protected SERV servico;

    //construtor para injeção de dependência
    public BaseController(SERV servico) {
        this.servico = servico;
    }

    @GetMapping
    public ResponseEntity<List<ENT>> listar() {
        return ResponseEntity.ok(servico.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ENT> buscarPorId(@PathVariable Long id) {
        return servico.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping 
    public ResponseEntity<ENT> criar(@RequestBody ENT entidade) {
        ENT salvo = servico.salvar(entidade);
        return ResponseEntity.ok(salvo);
        //em produção o ideal seria retornar - created (201) com URI
    }

    @PutMapping("/{id}")
    public ResponseEntity<ENT> atualizar(@PathVariable Long id, @RequestBody ENT entidade) {
        //simples verificação de o id da url bate com o id do corpo (se houver)
        entidade.setId(id);
        return ResponseEntity.ok(servico.salvar(entidade));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        servico.deletar(id);
        return ResponseEntity.noContent().build();
    }

}
