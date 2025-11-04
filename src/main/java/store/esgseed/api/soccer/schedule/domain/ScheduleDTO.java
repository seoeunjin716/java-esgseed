package store.esgseed.api.soccer.schedule.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ScheduleDTO {
    
    private String scheDate;

    private String stadiumId;

    private String gubun;

    private String hometeamId;

    private String awayteamId;

    private String homeScore;

    private String awayScore;
    
}
