package com.estudos.crud_base.domain.usuario;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import com.estudos.crud_base.core.model.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Table(name = "users") //"user" é uma palavra reservada no postgres, então usaremos "users"
@Entity(name = "users")
@Data
@EqualsAndHashCode(callSuper = true)
public class Usuario extends BaseEntity implements UserDetails {

    @Column(unique = true) //login não pode repetir
    private String login;

    private String password; //sera a senha hash (criptografada)

    private String role; // ex: admin, user

    //metedos obrigatorios do userdetails
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        //define o perfil do usuario, se for nulo assumirá user
        if (this.role == null) return List.of(new SimpleGrantedAuthority("ROLE_USER"));
        return List.of(new SimpleGrantedAuthority("ROLE_" + this.role));   
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return login; //o spring chama de username, nós vamos chamar de login aqui.
    }
    
    //configurações de conta (vamos deixar tudo true para simplificar)
    @Override
    //significa que a conta não esta expirada. ex real: conta valida ate 31/12/2026 depois disso expira automaticamente.
    public boolean isAccountNonExpired() { return true; }

    @Override
    //significa que não estará bloqueada, ex real: 5 tentativas errada bloqueia 30 min 
    public boolean isAccountNonLocked() { return true; }

    @Override
    //a senha não expira. ex real: sistema que obriga a trocar de senha em determinado tempo 
    public boolean isCredentialsNonExpired() { return true; }

    @Override
    //usuario ativo no sistema. ex real: conta desativada pelo admin 
    public boolean isEnabled() { return true; }

}
