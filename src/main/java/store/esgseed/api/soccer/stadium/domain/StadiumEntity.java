package store.esgseed.api.soccer.stadium.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "stadiums")
public class StadiumEntity {

    @Id
    private Long id;
    
    private String stadiumId;      // PK

    private String stadiumName;

    private String hometeamId;     // team.team_id 연관

    private String seatCount;

    private String address;

    private String ddd;

    private String tel;
}
