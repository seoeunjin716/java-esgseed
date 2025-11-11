package store.esgseed.api.soccer.search.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import store.esgseed.api.common.domain.Messenger;
import store.esgseed.api.soccer.player.service.PlayerService;
import store.esgseed.api.soccer.schedule.service.ScheduleService;
import store.esgseed.api.soccer.stadium.service.StadiumService;
import store.esgseed.api.soccer.team.service.TeamService;

@Service
@RequiredArgsConstructor
public class SoccerSearchFacadeImpl implements SoccerSearchFacade {

    private final PlayerService playerService;
    private final ScheduleService scheduleService;
    private final StadiumService stadiumService;
    private final TeamService teamService;

    @Override
    public Messenger findByKeyword(String keyword) {
        System.out.println("=================================");
        System.out.println("검색어: " + keyword);
        System.out.println("=================================");
        
        // TODO: 추후 각 서비스에서 검색 후 결과를 통합하여 반환
        // 예시:
        // List<PlayerDTO> players = playerService.findByKeyword(keyword);
        // List<ScheduleDTO> schedules = scheduleService.findByKeyword(keyword);
        // List<StadiumDTO> stadiums = stadiumService.findByKeyword(keyword);
        // List<TeamDTO> teams = teamService.findByKeyword(keyword);
        
        return Messenger.builder()
                .message("검색어 '" + keyword + "' 수신 완료")
                .build();
    }
}

