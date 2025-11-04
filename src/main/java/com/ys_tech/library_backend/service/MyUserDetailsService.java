package com.ys_tech.library_backend.service;

import com.ys_tech.library_backend.model.Admin;
import com.ys_tech.library_backend.model.AdminPrinciple;
import com.ys_tech.library_backend.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class MyUserDetailsService implements UserDetailsService {

    private final AdminRepository adminRepository;

    public MyUserDetailsService(AdminRepository adminRepository){
        this.adminRepository=adminRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<Admin> optAdmin=adminRepository.findByEmail(username);
        if (optAdmin.isPresent()) return new AdminPrinciple(optAdmin.get());
        throw new UsernameNotFoundException("Admin not found with email: "+username);
    }
}
