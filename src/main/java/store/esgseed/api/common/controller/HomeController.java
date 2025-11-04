package store.esgseed.api.common.controller;

import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import store.esgseed.api.common.domain.Messenger;


@Tag(name = "Home", description = "홈 API")
@RestController
public class HomeController {
    
    @Operation(
        summary = "홈 페이지 조회",
        description = "애플리케이션의 홈 페이지를 조회합니다. 성공 메시지를 반환합니다."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "성공적으로 조회됨"
        )
    })
    @GetMapping("/")
    public ResponseEntity<Void> home() {
        return ResponseEntity.status(302)
                .location(URI.create("/swagger-ui.html"))
                .build();
    }

}
