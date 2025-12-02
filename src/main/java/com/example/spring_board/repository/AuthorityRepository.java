package com.example.spring_board.repository;

import com.example.spring_board.model.Authority;
import com.example.spring_board.model.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AuthorityRepository extends JpaRepository<Authority, Long> {
    List<Authority> findByMember(Member member);
}
