package com.ys_tech.library_backend.repository;

import com.ys_tech.library_backend.model.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MemberRepository extends JpaRepository<Member,Long> {
    Optional<Member> findByPhoneNo(String phoneNo);
}
