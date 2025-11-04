package com.ys_tech.library_backend.controller;

import com.ys_tech.library_backend.DTO.Request.CreateAdminRequest;
import com.ys_tech.library_backend.DTO.Response.AuthResponse;
import com.ys_tech.library_backend.model.Admin;
import com.ys_tech.library_backend.service.AdminService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AdminAuthController {

    private final AdminService adminService;

    public AdminAuthController(AdminService adminService){
        this.adminService=adminService;
    }
    @PostMapping("/adminLogin")
    public ResponseEntity<AuthResponse> logIn(@RequestBody CreateAdminRequest request){
        Admin admin=adminService.authenticate(request.getEmail(),request.getPassword());
        AuthResponse response=new AuthResponse(admin.getEmail(), true);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }


}
