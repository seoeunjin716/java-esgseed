package store.esgseed.api.soccer.schedule.domain;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ScheduleVO {
    private String scheDate;

    private String stadiumId;

    private String gubun;

    private String hometeamId;

    private String awayteamId;

    private String homeScore;

    private String awayScore;
}
