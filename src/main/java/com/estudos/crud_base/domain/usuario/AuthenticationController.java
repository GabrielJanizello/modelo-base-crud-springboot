package com.estudos.crud_base.domain.usuario;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.RestController;
import com.estudos.crud_base.core.security.TokenService;
import com.estudos.crud_base.core.service.AuthService;
import com.estudos.crud_base.domain.usuario.dto.AuthenticationDTO;
import com.estudos.crud_base.domain.usuario.dto.LoginResponseDTO;
import com.estudos.crud_base.domain.usuario.dto.RegisterDTO;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;


/**
 * RestController diz ao Spring: "Esta classe vai receber requisições http e devolver JSON".
 * RequestMapping("/auth") define que todas as rotas aqui começam com "localhost:8080/auth".
 */
@RestController
@RequestMapping("/auth")
public class AuthenticationController {

    private final AuthService authService;
    
    //1 o juiz que configuramos, ele sabe verificar se a senha esta certa
    @Autowired
    private AuthenticationManager authenticationManager;

    //2 nosso repositorio para salvar ou buscar usuarios no banco de dados
    @Autowired
    private UsuarioRepository repository;

    //3 nossa fabrica de crachá
    @Autowired
    private TokenService tokenService;

    AuthenticationController(AuthService authService) {
        this.authService = authService;
    }

    /**
     * ROTA DE REGISTRO (criar conta)
     * POST http://localhost:8080/auth/register
     */

    @PostMapping("/register")
    public ResponseEntity register (@RequestBody RegisterDTO data) {

        //1 regra de negocio, nao podemos ter dois usuarios com o mesmo login 
        //se a busca no banco retornar algo diferente de nulo, o usuario ja existe
        if (this.repository.findByLogin(data.login()) != null) {
            //retorna erro 400 bad request
            return ResponseEntity.badRequest().build();
        }

        //2 a magica da segurança, criptografar a senha
        //pegamos a senha que veio no json ex 123 e transformaremos e um hash irreversivel
        String encryptedPassword = new BCryptPasswordEncoder().encode(data.password());

        //3 montamos o objeto usuario que vai ser salvo no postgre
        Usuario newUser = new Usuario();
        newUser.setLogin(data.login());
        newUser.setPassword(encryptedPassword); //salvamos a senha critografada nunca a original!!!
        newUser.setRole(data.role());

        //4 salva no banco
        this.repository.save(newUser);

        //5 retorna sucesso 200 ok
        return ResponseEntity.ok().build();
    }
    
    /**
     * ROTA DE LOGIN (entrar no sistema)
     * POST http://localhost:8080/auth/login
     */
    @PostMapping("/login")
    public ResponseEntity login(@RequestBody AuthenticationDTO data) {

        //1 empacota os dados de login e senha em um formato que o spring security entende 
        var usernamePassword = new UsernamePasswordAuthenticationToken(data.login(), data.password());

        //2 chama o juiz authenticationmanager
        //ele vai usar o AuthService para ir no banco, pegar o usuario e bater as senhas
        //se a senha estiver errada o codigo para aqui e devolve um erro 403 forbidden
        var auth = this.authenticationManager.authenticate(usernamePassword);

        //3 se o codigo chegou ate aqui a senha estava certa
        //pegamos o usuario autenticado e mandamos para o tokenservice gerar o jwt
        var token = tokenService.generateToken((Usuario) auth.getPrincipal());

        //4 devolvemos um json contendo apenas o token usando o nosso dto de resposta
        return ResponseEntity.ok(new LoginResponseDTO(token));
    }

}

/*fizemos dessa maneira pq:
Criptografia Cedo: no registro a primeira coisa que fazemos com a senha é passá-la pelo BCryptPasswordEncoder(). Se o nosso banco de dados vazar amanhã, ninguem consegue descobrir a senha dos nossos usuarios, pois o BCrypt é incrivelmente complexo de ser quebrado.

Delegação de Responsabilidade: No login, nós não fazemos if (senhaDoBanco == senhaDigitada). Deixamos o authenticationManager.authenticate(...) fazer isso. É mais seguro e segue o padrão do framework.

Uso dos DTOs: Repare no @RequestBody. O Spring pega automaticamente o JSON que nos digitarmos no Postman e converte perfeitamente para os campos do RegisterDTO ou AuthenticationDTO. */
