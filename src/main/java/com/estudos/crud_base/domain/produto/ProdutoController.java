package com.estudos.crud_base.domain.produto;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.estudos.crud_base.core.controller.BaseController;

//a porta de entrada da api (rotas HTTP)
@RestController
@RequestMapping("/api/produtos")
//a classe basecontroller definiu os metodos @getmapping, @postmapping, mas não definiu a url
//e então é aqui na classe filha que decidimos onde esses metodos vão funcionar
//o getmapping herdado vira GET /api/produtos e o postmapping vira POST /api/produtos
public class ProdutoController extends BaseController<Produto, ProdutoRepository, ProdutoService> {
    
    //contrutor obrigatorio
    public ProdutoController(ProdutoService service) {
        super(service);
        //o super pasa o ProdutoService para a classe pai (BaseController)
        //assim a basecontroller consegue usar o serviço correto para listar/salvar
    }

}
