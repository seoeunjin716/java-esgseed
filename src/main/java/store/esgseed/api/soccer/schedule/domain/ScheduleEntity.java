package store.esgseed.api.soccer.schedule.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "schedules")
public class ScheduleEntity {

    @Id
    private Long id;

    private String scheDate;

    private String stadiumId;

    private String gubun;

    private String hometeamId;

    private String awayteamId;

    private String homeScore;

    private String awayScore;
}
