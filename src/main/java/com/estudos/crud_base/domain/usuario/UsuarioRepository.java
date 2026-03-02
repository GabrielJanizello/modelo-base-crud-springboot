package com.estudos.crud_base.domain.usuario;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;
import com.estudos.crud_base.core.repository.BaseRepository;

//precisamos buscar usuarios pelo login para verificar a senha
//aqui irá herdar nosso BaseRepository ganhando o crud padrão, mas adiciona o metodo findByLogin
@Repository
public interface UsuarioRepository extends BaseRepository<Usuario> {
    
    //metodo magico do jpa - select *from users where login = ?
    UserDetails findByLogin(String login);

}
