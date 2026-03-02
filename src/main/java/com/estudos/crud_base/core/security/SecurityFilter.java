package com.estudos.crud_base.core.security;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.estudos.crud_base.domain.usuario.UsuarioRepository;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component //diz ao spring - transforme essa classe em um componente gerenciado por voce, sem isso o spring nao saberia que esse filtro existe
public class SecurityFilter extends OncePerRequestFilter {

    @Autowired
    private TokenService tokenService; // nossa maquina de ler/gerar tokens 

    @Autowired
    private UsuarioRepository usuarioRepository; //acesso ao banco para buscar o usuario

    //esse é o metodo principal, ele é excecutado uma vez a cada requisiçao http que chega na nossa api
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        //1 tenta pegar o token do cabeçalho da requisiçao
        var token = this.recoverToken(request);

        //2 se o token nao for nulo, ou seja o usuario mandou o crachá
        if (token != null) {

            //3 pede para o tokenservice validar, se for valido ele devolve o login
            //se for falso/expirado, ele devolve uma string vazia
            var login = tokenService.validateToken(token);

            //4 se o login nao estiver vazio, o token é autêntico
            if (!login.isEmpty()) {

                //5 vai no banco de dados e busca todos os dados desse usuario
                UserDetails user = usuarioRepository.findByLogin(login);

                //6 cria um objeto de autenticaçao que o spring security entende
                //passamos o usuario, as credenciais (nulo, pois ja validamos pelo token) e as permissoes (roles)
                var authentication = new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());

                //7 a magica acontece aqui, salva a autenticaçao no contexto do spring
                //é como dar um grito na empresa para o spring dizendo que esse usuario esta logado e pode passar
                SecurityContextHolder.getContext().setAuthentication(authentication);

            }
        }

        //8 independente de ter token ou nao, chama o prox filtro da corrente
        //se a rota precisar de segurança e ele nao tiver token (passou direto pelos ifs)
        //o spring vai bloquear la na frente devolvendo erro 403 forbidden
        filterChain.doFilter(request, response);

    }

    //metodo aux para extrair apenas o codigo do token de dentro do cabeçalho http
    private String recoverToken(HttpServletRequest request) {
        //pega o valor do cabeçalho chamado "Authorization"
        var authHeader = request.getHeader("Authorization");

        //se o cabeçalho nao existir (usuario nao mandou token), retorna null
        if (authHeader == null) return null;

        //o padrão web manda o token assim: "Bearer eyJhbGciOiJIUz..."
        //o replace tira a palavra "Bearer" e o espaço, deicando apenas o codigo jwt limpo
        return authHeader.replace("Bearer", "");
    }

    
}

/*ANOTAÇAO DE FUNCIONAMENTO:
visualizaçao de como acontece na pratica quando testamos no postman. 
a chegada (recoverToken) quando mandamos um get para /api/produtos o filtro intercepta, ele olha o header da requisiçao procurando a chave Authorization.
lembrando que no postman selecionamos bearer token, e é exatamente isso que ele esta buscando, se ele achar bearer 12345, ele corta a palavra bearer e guarda o 12345.

a validaçao (validateToken) ela entrega esse 12345 para o TokenService, se for o token verdadeiro que geramos no login o serviço descriptografa e diz que a assinatura confere
e esse token pertence ao nosso usuario.

o contexto (SecurityContextHolder) api rest sao stateless, o spring esquece quem é voce, por isso toda vez que mandamos uma requisiçao o filtro precisa buscar nosso usuario
no banco de dados e forçar o spring a lembrar.
*/
