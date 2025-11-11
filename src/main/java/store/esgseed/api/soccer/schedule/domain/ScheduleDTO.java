package store.esgseed.api.soccer.schedule.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ScheduleDTO {
    
    private String scheDate;

    private String stadiumUk;

    private String gubun;

    private String hometeamUk;

    private String awayteamUk;

    private String homeScore;

    private String awayScore;
    
}
