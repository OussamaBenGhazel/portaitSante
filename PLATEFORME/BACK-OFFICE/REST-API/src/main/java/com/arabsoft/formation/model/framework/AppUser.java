package com.arabsoft.specifique.digimeh.model.framework;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;

import com.arabsoft.specifique.digimeh.dto.securite.MenuDto;
import com.arabsoft.specifique.digimeh.dto.securite.MicroserviceDto;
import com.arabsoft.specifique.digimeh.projection.securite.UtilisateurProjection;

import lombok.Data;
@Data
public class AppUser extends User {

    public AppUser(String username, String password, Boolean enabled, Boolean accountNonExpired,
            Boolean credentialsNonExpired, Boolean accountNonLocked,
            Collection<? extends GrantedAuthority> authorities) {
        super(username, password, enabled, accountNonExpired, credentialsNonExpired, accountNonLocked, authorities);
    }

    public AppUser(String username, String password, Collection<? extends GrantedAuthority> authorities,
            UtilisateurProjection utilisateur) {
        super(username, password, authorities);
        this.utilisateur = utilisateur;
    }

    public AppUser(String username, String password, Collection<? extends GrantedAuthority> authorities,
            UtilisateurProjection utilisateur, List<MenuDto> listMenu,
            List<MicroserviceDto> listMicroservice) {
        super(username, password, authorities);
        this.utilisateur = utilisateur;
        this.listMenu = listMenu;
        this.listMicroservice = listMicroservice;
    }

    private UtilisateurProjection utilisateur;

    private List<MenuDto> listMenu;

    private List<MicroserviceDto> listMicroservice;
}
