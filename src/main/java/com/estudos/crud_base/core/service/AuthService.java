package com.estudos.crud_base.core.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.estudos.crud_base.domain.usuario.UsuarioRepository;

@Service //vamos dizer ao spring para gerenciar esta classe e deixa-la pronta para uso
//implements userdetailservice é a interface oficial do spring security
//ao assinar esse "contrato" somos obrigados a implementar o metodo loaduserbyusername
public class AuthService implements UserDetailsService {
    
    //injetamos nosso repositorio para conseguirmos buscar dados lá no postgre
    @Autowired
    private UsuarioRepository repository;

    //esse metodo é chamado automaticamente pelo spring security sempre que um usuario tentar fazer login na nossa rota /auth/login
    //@param username o login que o usuario digitou no postman
    //@return userdetails os dados do usuario (login, senha criptografada, permissoes)
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        //vamos ao nosso banco de dados e procuramos alguem com esse login
        UserDetails usuario = repository.findByLogin(username);

        //se nao encontrar ningúem com esse login o spring lança uma exceçao automatica
        if (usuario == null) {
            throw new UsernameNotFoundException("Usuário não encontrado!");
        }

        //retorna o usuario encontrado com a senha criptografada que esta no banco
        //o spring security vai pegar essa senha do banco e comparar com a senha que foi digitada no postman pra ver se bate
        return usuario;

    }
}

//vamos imaginar a cena no postman para entender a utilizade dessa classe: 
//no postman manda um post para /auth/login com json: {"login": "gabriel", "passoword": "123"}.
//no controlador nós vamos entregar esses dados para o gerenciador de auetnticaçao do spring
//o gerenciador vai ver as informaçoes que demos e vai ver qual a senha verdadeira que esta salva no sistema
//e ai nesse momento que o gerenciador aciona o nosso authservice, o metodo loadbyusername roda, vai no postgre e devolve o objeto inteiro gabriel(contendo a senha criptografada)
//o spring pega a senha 123, passa pelo algoritmo de criptografia e compara com o hash, se forem iguais ele permite o login e gera o token. 
//resumo: essa classe ensina ao spring boot onde e como encontrar os seus usuarios

