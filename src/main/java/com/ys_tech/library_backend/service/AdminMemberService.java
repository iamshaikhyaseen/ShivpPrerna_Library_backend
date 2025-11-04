package com.ys_tech.library_backend.service;

import com.ys_tech.library_backend.DTO.Request.AddMemberRequest;
import com.ys_tech.library_backend.ExceptionHandler.GlobalException;
import com.ys_tech.library_backend.model.Member;
import com.ys_tech.library_backend.repository.MemberRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdminMemberService {

    private final MemberRepository memberRepository;

    public AdminMemberService(MemberRepository memberRepository){
        this.memberRepository=memberRepository;
    }


    public Member getMemberById(Long id){
        Optional<Member> optionalMember=memberRepository.findById(id);
        if(optionalMember.isEmpty()) throw new GlobalException("Member not found with id: "+id);
        return optionalMember.get();
    }


    public Member getMemberByPhoneNo(String phoneNo){
        Optional<Member> optionalMember=memberRepository.findByPhoneNo(phoneNo);
        if(optionalMember.isEmpty()) throw new GlobalException("Member not found with Phone No: "+phoneNo);
        return optionalMember.get();
    }


    public List<Member> getAllMembers(){
        List<Member> members=memberRepository.findAll();
        if (members.isEmpty()) throw new GlobalException("No Members yet..");
        return members;
    }


    public Member addMember(AddMemberRequest request){
        if(request.getAddress()==null) throw new GlobalException("Address cannot be empty!");
        if (request.getName()==null) throw new GlobalException("Name cannot be empty!");
        if (request.getPhoneNo()==null) throw new GlobalException("{PhoneNo} cannot be empty!");
        else if (memberRepository.findByPhoneNo(request.getPhoneNo()).isPresent()) throw new GlobalException(("Member already exists with Phone No: "+request.getPhoneNo()));
        Member member=new Member(request.getName(), request.getPhoneNo(), request.getEmail(), request.getAddress());
        return memberRepository.save(member);
    }

    public Member updateMember(Long id,AddMemberRequest request){
        Member member=getMemberById(id);
        member.setAddress(request.getAddress());
        member.setEmail(request.getEmail());
        member.setName(request.getName());
        member.setPhoneNo(request.getPhoneNo());
        return memberRepository.save(member);
    }


    public void deleteMember(Long id){
        Member member=getMemberById(id);
        memberRepository.delete(member);
    }

//    public Member updateMember(AddMemberRequest request){
//        Member member=getMemberByPhoneNo(request.getPhoneNo());
//
//    }

}
