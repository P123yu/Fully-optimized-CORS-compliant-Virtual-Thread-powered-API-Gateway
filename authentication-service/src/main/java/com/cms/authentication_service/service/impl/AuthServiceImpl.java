package com.cms.authentication_service.service.impl;

import com.cms.authentication_service.entity.Feature;
import com.cms.authentication_service.entity.Role;
import com.cms.authentication_service.entity.User;
import com.cms.authentication_service.repository.FeatureRepository;
import com.cms.authentication_service.repository.RoleRepository;
import com.cms.authentication_service.repository.UserRepository;
import com.cms.authentication_service.service.AuthService;
import com.cms.authentication_service.util.Constant;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final FeatureRepository featureRepository;
    private final RoleRepository roleRepository;


    @Override
    public User getUserByUsername(String username) {
        return userRepository
                .findByUsernameAndIsActiveTrue(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException("Username not found"));
    }

    @Override
    public List<String> getRoles(User user) {
        if (user == null || user.getRoleId() == null) {
            return List.of();
        }
        return roleRepository.findById(user.getRoleId())
                .map(Role::getName)
                .map(List::of)
                .orElse(List.of());
    }

    @Override
    public List<String> getFeatures(User user) {
        if (user == null || user.getRoleId() == null) {
            return List.of();
        }
        List<Feature> features = featureRepository.getAllFeatureByRoleId(user.getRoleId());
        return features.stream()
                .map(Feature::getName)
                .collect(Collectors.toList());
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities(User user) {
        if (user == null || user.getRoleId() == null) {
            return List.of();
        }
        List<Feature> features = featureRepository.getAllFeatureByRoleId(user.getRoleId());
        return features.stream()
                .map(feature -> new SimpleGrantedAuthority(Constant.FEATURE_PREFIX + feature.getName()))
                .collect(Collectors.toList());
    }

}



