package Likelion13th.FrontEndApiTest.repository;

import Likelion13th.FrontEndApiTest.domain.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MemberRepository extends JpaRepository<Member, Long> {
    Optional<Member> findByUserId(String userId);
    Optional<Member> findById(Long id);
}
