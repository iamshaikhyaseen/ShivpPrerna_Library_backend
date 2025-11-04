package com.ys_tech.library_backend.controller;

import com.ys_tech.library_backend.DTO.Request.AddBookRequest;
import com.ys_tech.library_backend.DTO.Request.AddMemberRequest;
import com.ys_tech.library_backend.model.Member;
import com.ys_tech.library_backend.service.AdminMemberService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/members")
public class AdminMemberController {

    private final AdminMemberService adminMemberService;

    public AdminMemberController (AdminMemberService adminMemberService){
        this.adminMemberService=adminMemberService;
    }


    @GetMapping("/all")
    public ResponseEntity<List<Member>> getAllMembers(){
        List<Member> members=adminMemberService.getAllMembers();
        return new ResponseEntity<>(members, HttpStatus.OK);
    }


    @GetMapping("/{id}")
    public ResponseEntity<Member> getMemberById(@PathVariable Long id){
        Member member=adminMemberService.getMemberById(id);
        return new ResponseEntity<>(member,HttpStatus.OK);
    }


    @PostMapping("/add")
    public ResponseEntity<Member> addMember(@RequestBody AddMemberRequest request){
        Member member=adminMemberService.addMember(request);
        return new ResponseEntity<>(member,HttpStatus.CREATED);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteMember(@PathVariable Long id){
        adminMemberService.deleteMember(id);
        return new ResponseEntity<>("Member deleted with id: "+id,HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Member> updateMember(@PathVariable Long id,@RequestBody AddMemberRequest request){
        Member member=adminMemberService.updateMember(id,request);
        return new ResponseEntity<>(member,HttpStatus.CREATED);
    }

}
