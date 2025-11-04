package com.ys_tech.library_backend.service;

import com.ys_tech.library_backend.ExceptionHandler.GlobalException;
import com.ys_tech.library_backend.model.Admin;
import com.ys_tech.library_backend.repository.AdminRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AdminService {

    private final AdminRepository adminRepository;

    private final PasswordEncoder encoder;

    public AdminService(AdminRepository adminRepository,PasswordEncoder encoder){
        this.adminRepository=adminRepository;
        this.encoder=encoder;
    }

    public Admin createAdmin(String email, String password){
        if (adminRepository.findByEmail(email).isPresent()) throw new GlobalException("Admin already present with email: "+email);
        Admin admin=new Admin();
        admin.setEmail(email);
        admin.setPassword(encoder.encode(password));
        return adminRepository.save(admin);
    }

    public Admin getAdminByEmail(String email){
        Optional<Admin> optionalAdmin=adminRepository.findByEmail(email);
        if (optionalAdmin.isEmpty()) throw new GlobalException("Admin not found with email: "+email);
        return optionalAdmin.get();
    }

    public void deleteAdmin(String email){
        Admin admin=getAdminByEmail(email);
        adminRepository.delete(admin);
    }

    public Admin authenticate(String email, String password){
        Admin admin=getAdminByEmail(email);
        if (!encoder.matches(password,admin.getPassword()))
            throw new GlobalException("Invalid Password");
        return admin;
    }

}
