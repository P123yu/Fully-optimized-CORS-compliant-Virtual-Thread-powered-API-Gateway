package com.cms.authentication_service.service;

import com.cms.authentication_service.entity.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;

@Service
public interface AuthService {

    User getUserByUsername(String username);
    List<String> getFeatures(User user);
    List<String> getRoles(User user);
    Collection<? extends GrantedAuthority> getAuthorities(User user);

}
