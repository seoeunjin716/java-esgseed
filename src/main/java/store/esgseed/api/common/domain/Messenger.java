package store.esgseed.api.common.domain;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Schema(description = "API 응답 메시지")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Messenger {

    @Schema(description = "응답 코드", example = "200")
    private int code;
    
    @Schema(description = "응답 메시지", example = "성공")
    private String message;
    public int getCode() {
        return code;
    }
    public void setCode(int code) {
        this.code = code;
    }
    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }
}
