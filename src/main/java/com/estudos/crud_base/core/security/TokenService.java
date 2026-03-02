package com.estudos.crud_base.core.security;

import java.util.Date;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.estudos.crud_base.domain.usuario.Usuario;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

//aqui será nossa fábrica de crachás 
//generatetoken irá pegar um usuario logado e cria uma string criptografada jwt que vale por um tempo
//validatetoken irá receber uma string, verifica se a assinatura é nossa e se não está expirada. se for valido devolve o login do usuario.

@Service //dira ao spring para criar uma instancia dessa classe e deixar guardada
//e injeta automaticamente quando precisar dela e outros lugares como no controller ou no filtro
public class TokenService {
    
    //o spring injeta o valor do application.properties aqui
    @Value("${api.security.token.secret}")
    private String secret;

    private SecretKey getKey() {
        return Keys.hmacShaKeyFor(secret.getBytes());
        //getbytes transforma a string de senha em um array de bytes que é o formato que a criptografia entende
    }

    //engrenagem 1, cria o token ou nosso "crachá"
    //chamado quando o usuario acerta o login e senha
    public String generateToken(Usuario usuario) {
        return Jwts.builder()
                //quem é o dono desse token? subject, salvamos o login dele aqui dentro
                .setSubject(usuario.getLogin())
                //quem emitiu esse token? issuer, apenas para identificaçao da nossa api
                .setIssuer("API CrudTemplate")
                //quando esse token foi criado? agora
                .setIssuedAt(new Date())
                //quando ele vence
                .setExpiration(new Date(System.currentTimeMillis() +2 * 60 * 60 * 1000))
                //usamos nossa chave secreta e o algoritmo hs256 para carimbar o token
                //se alguem tentar alterar o conteúdo do token depois de gerado essa assinatura quebra
                .signWith(getKey(), SignatureAlgorithm.HS256)
                //compacta tudo em uma string
                .compact();
    }

    //engrenagem 2, ler e validar o token ou nosso "crachá"
    //chamado em todas as requisições para ver se o usuario pode entrar
    public String validateToken(String token) {
        try{
            //o parsebuilder é o "leitor de código de barras" do nosso token.
            return Jwts.parserBuilder()
                    //damos a nossa chave secreta para ele conferir se a assinatura bate
                    .setSigningKey(getKey())
                    .build()
                    //vai ler o token assinado jws, se o token tiver expirado, com assinatura errada, ou adulterado essa linha da erro e joga para o catch
                    .parseClaimsJws(token)
                    //extrai a parte principal onde guardamos as infos
                    .getBody()
                    //pega o subject que definimos no generatetoken como sendo o login
                    .getSubject();
        } catch (Exception e) {
            return "";
        }
    }
}
