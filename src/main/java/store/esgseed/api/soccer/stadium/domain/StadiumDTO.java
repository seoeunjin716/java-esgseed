package store.esgseed.api.soccer.stadium.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StadiumDTO {

    private String stadiumId;      // PK

    private String stadiumName;

    private String hometeamId;     // team.team_id 연관

    private String seatCount;

    private String address;

    private String ddd;

    private String tel;

    
}
