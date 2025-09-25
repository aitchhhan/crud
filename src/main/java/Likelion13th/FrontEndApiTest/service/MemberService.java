package Likelion13th.FrontEndApiTest.service;

import Likelion13th.FrontEndApiTest.domain.Member;
import Likelion13th.FrontEndApiTest.exception.*;
import Likelion13th.FrontEndApiTest.repository.MemberRepository;
import Likelion13th.FrontEndApiTest.security.JwtUtility;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import static Likelion13th.FrontEndApiTest.dto.MemberDTO.*;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MemberService {

    private final MemberRepository memberRepository;
    private final JwtUtility jwtUtility;

    public Member tokenToMember(String token){
        return memberRepository.findByUserId(jwtUtility.validateToken(token).getSubject())
                .orElseThrow(InvalidUserIdException::new);
    }

    @Transactional
    public ResUserIdAndNickname signUp(SignUpReq req) {
        if (memberRepository.findByUserId(req.getUserId()).isPresent()) {
            throw new IsPresentUserIdException();
        }
        memberRepository.save(new Member(req.getUserId(), req.getPassword(), req.getNickname()));
        return new ResUserIdAndNickname(req.getUserId(), req.getNickname());
    }

    @Transactional
    public TokenWithoutBearer login(LoginReq req) {
        Member member = memberRepository.findByUserId(req.getUserId()).orElseThrow(InvalidUserIdException::new);
        if (!member.checkPassword(req.getPassword())) {
            throw new InvalidPasswordException();
        }
        return new TokenWithoutBearer(jwtUtility.generateToken(req.getUserId()));
    }

    @Transactional
    public ResUserIdAndNickname updateNickname(String token, updateNicknameReq req) {
        Member member = tokenToMember(token);
        member.setNickname(req.getNickname());
        return new ResUserIdAndNickname(member.getUserId(), member.getNickname());
    }

    public ResMemberWithoutPassword findByUserId(String token) {
        Member member = tokenToMember(token);
        return new ResMemberWithoutPassword(member.getId(), member.getUserId(), member.getNickname());
    }

    @Transactional
    public void deleteMemebr(String token) {
        memberRepository.delete(tokenToMember(token));
    }
}
