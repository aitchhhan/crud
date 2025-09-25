package Likelion13th.FrontEndApiTest.controller;

import Likelion13th.FrontEndApiTest.exception.EmptyJwtException;
import Likelion13th.FrontEndApiTest.service.MemberService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static Likelion13th.FrontEndApiTest.dto.MemberDTO.*;

@RestController
@RequiredArgsConstructor
@Tag(name = "Member 관련")
public class MemberController {

    private final MemberService memberService;

    @Operation(summary = "회원가입", description = "body에 json 형태로 userId, password, nickname 넣으면 됨",
            responses = {@ApiResponse(responseCode = "201", description = "생성 성공"),
                    @ApiResponse(responseCode = "409", description = "그 userId에 해당하는 멤버가 이미 존재합니다.")})
    @PostMapping("/signup")
    public ResponseEntity<ResUserIdAndNickname> signUp(@RequestBody SignUpReq req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(memberService.signUp(req));
    }

    @Operation(summary = "로그인", description = "body에 json 형태로 userId, password 넣으면 됨",
            responses = {@ApiResponse(responseCode = "200", description = "로그인 성공, JWT 발급"),
                    @ApiResponse(responseCode = "404", description = "1. userId에 해당하는 멤버가 없습니다.<br>2. password가 틀렸습니다.")})
    @PostMapping("/login")
    public ResponseEntity<TokenWithoutBearer> login(@RequestBody LoginReq req) {
        memberService.login(req);
        return ResponseEntity.status(HttpStatus.OK).body(memberService.login(req));
    }

    @Operation(summary = "로그인을 통해 발급된 JWT로 현재 로그인한 사용자 닉네임 변경", description = "Header에 Bearer token필요, body에 json 형태로 nickname 넣으면 됨",
            responses = {@ApiResponse(responseCode = "200", description = "수정 성공")})
    @PutMapping("/update")
    public ResponseEntity<ResUserIdAndNickname> updateNickname(@RequestHeader("Authorization") String token, @RequestBody updateNicknameReq req) {
        return ResponseEntity.status(HttpStatus.OK).body(memberService.updateNickname(token, req));
    }

    @Operation(summary = "로그인을 통해 발급된 JWT로 현재 로그인한 사용자 조회", description = "Header에 Bearer token 필요",
            responses = {@ApiResponse(responseCode = "200", description = "조회 성공")})
    @GetMapping("/find")
    public ResponseEntity<ResMemberWithoutPassword> findById(@RequestHeader("Authorization") String token) {
        if (token == null) {
            throw new EmptyJwtException();
        }
        return ResponseEntity.status(HttpStatus.OK).body(memberService.findByUserId(token));
    }

    @Operation(summary = "로그인을 통해 발급된 JWT로 현재 로그인한 사용자 삭제", description = "Header에 Bearer token 필요",
            responses = {@ApiResponse(responseCode = "200", description = "삭제 성공")})
    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteMemebr(@RequestHeader("Authorization") String token) {
        memberService.deleteMemebr(token);
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
