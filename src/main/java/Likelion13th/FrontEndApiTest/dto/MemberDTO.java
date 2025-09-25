package Likelion13th.FrontEndApiTest.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

public class MemberDTO {

    @Data
    @AllArgsConstructor
    public static class TokenWithoutBearer {
        @Schema(description = "Bearer이 붙지 않은 token", example = "eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJ0ZXN0MSIsImlhdCI6MTczNzYzODI4MiwiZXhwIjoxNzM3NjQxODgyfQ.lzUJb91XC5b-FHyWAt6u3vXk1SJxQLli6Fq7EKw-KTjvUzMxlEvFRp-xOpHqzibLUsVTNIn2q34pfJ2C0rT8iw")
        String token;
    }

    @Data
    public static class SignUpReq {
        @Schema(description = "아이디", example = "userId")
        String userId;
        @Schema(description = "비밀번호", example = "qwer1234")
        String password;
        @Schema(description = "닉네임", example = "아기사자")
        String nickname;
    }

    @Data
    public static class LoginReq {
        @Schema(description = "아이디", example = "userId")
        String userId;
        @Schema(description = "비밀번호", example = "qwer1234")
        String password;
    }

    @Data
    public static class updateNicknameReq {
        @Schema(description = "닉네임", example = "아기사자")
        String nickname;
    }

    @Data
    @AllArgsConstructor
    public static class ResUserIdAndNickname {
        @Schema(description = "아이디", example = "userId")
        String userId;
        @Schema(description = "닉네임", example = "아기사자")
        String nickname;
    }
    @Data
    @AllArgsConstructor
    public static class ResMemberWithoutPassword {
        @Schema(description = "id", example = "1")
        Long id;
        @Schema(description = "아이디", example = "userId")
        String userId;
        @Schema(description = "닉네임", example = "아기사자")
        String nickname;
    }
}
