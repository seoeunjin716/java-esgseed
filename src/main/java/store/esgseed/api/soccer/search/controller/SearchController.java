package store.esgseed.api.soccer.search.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import store.esgseed.api.common.domain.Messenger;
import store.esgseed.api.soccer.search.service.SoccerSearchFacade;

@RestController
@RequestMapping("/soccer/search")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class SearchController {

    private final SoccerSearchFacade searchFacade;

    /**
     * 통합 검색 API
     * Player, Schedule, Stadium, Team 전체에서 키워드 검색
     * 
     * @param keyword 검색어
     * @return 통합 검색 결과
     */
    @GetMapping("/keyword")
    public ResponseEntity<Messenger> searchByKeyword(@RequestParam String keyword) {
        System.out.println("========================================");
        System.out.println("🔍 프론트에서 받은 검색어: " + keyword);
        System.out.println("========================================");
        
        return ResponseEntity.ok(searchFacade.findByKeyword(keyword));
    }
}

