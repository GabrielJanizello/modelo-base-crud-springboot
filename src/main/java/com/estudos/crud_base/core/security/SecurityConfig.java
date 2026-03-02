package com.estudos.crud_base.core.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration //avisa ao spring para ler esse arquivo quando o sistema iniciar pois contém configurações vitais
@EnableWebSecurity //liga a segurança da api e desliga o comportamento padrão (que bloqueava tudo e gerava senha no console)
public class SecurityConfig {
    
    //injetamos nosso "segurança da porta"
    @Autowired
    private SecurityFilter securityFilter;

    //regra 1: a cadeia de filtros (securityfilterchain)
    //aqui desenhamos o mapa de rotas: o que é publico e o que é privado.
    // o bean diz ao spring para pegar o retorno deste metodo e usar no sistema todo
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        return httpSecurity
                //1. desliga a proteção csrf. api rest (que nao usam cookies/sessao) nao precisam disso
                .csrf(csrf -> csrf.disable())

                //2. define que a nossa api é stateless
                //o servidor nao vai guardar a sessao do usuario. o token jwt sera o unico meio de lembrança
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                //3. regras de autorizaçao (quem pode acessar o que ?)
                .authorizeHttpRequests(authorize -> authorize
                    //libera requisiçoes post para a rota /auth/login (para qualquer um poder logar)
                    .requestMatchers(HttpMethod.POST, "/auth/login").permitAll()
                    //libera requisiçoes post para a rota /auth/register (para qualquer um poder criar conta)
                    .requestMatchers(HttpMethod.POST, "/auth/register").permitAll()
                    //opcional, libera o swagger/documentaçao se estiver usando
                    .requestMatchers("/v3/api-docs/**", "/swagger-ui/**").permitAll()
                    //para qualquer outra rota que nao foi especificada acima exija autenticaçao (token)
                    .anyRequest().authenticated()
                )

                //4. adiciona o nosso segurança (SecurityFilter) antes do filtro padrao do spring
                // ou seja, diz ao spring que antes de tentar bloquear o usuario deixar o meu securityfilter tentar leo o token jwt dele
                .addFilterBefore(securityFilter, UsernamePasswordAuthenticationFilter.class)

                //finaliza a contruçao das regras
                .build();
    }

    //regra 2: o gerenciador de autenticaçao, exportamos o authenticationManager do spring para podermos usa-lo no nosso AuthController
    //é ele que vai pegar o login/senha que o usuario digitou e chamar o authservice para comparar
    @Bean 
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    //regra 3: o criptografador de senhas (hash), ensina ao spring qual algoritmo estamos usando para esconder as senha no banco de dados
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

}

/*A Cadeia de Filtros (SecurityFilterChain): O Spring Security moderno (versão 3.x do Boot) usa essa sintaxe de "lambdas" (csrf -> csrf.disable()). Essa é a parte mais sensível. Se amanhã criarmos um controller para recuperar senhas (ex: /auth/recuperar-senha), é exatamente aqui, nos .requestMatchers(), que teremos que colocar um .permitAll() para liberar a rota, senão os usuários bloqueados não conseguirão pedir uma nova senha! */

/*O AuthenticationManager: Pense nele como o juiz. precisa desse @Bean aqui para que mais tarde o seu controlador possa "chamar o juiz" e dizer: "Toma esse login e senha aqui, vê se o cara está liberado". */

/*O PasswordEncoder: Se você não declarar esse @Bean, quando o juiz (AuthenticationManager) for comparar a senha digitada (123) com a do banco ($2a$10...) ele não vai saber como fazer a conversão matemática e todo login vai falhar. O BCrypt resolve isso sozinho. */
