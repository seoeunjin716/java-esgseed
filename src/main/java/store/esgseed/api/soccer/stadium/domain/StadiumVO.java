package store.esgseed.api.soccer.stadium.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class StadiumVO {

    private String stadiumId;      // PK

    private String stadiumName;

    private String hometeamId;     // team.team_id 연관

    private String seatCount;

    private String address;

    private String ddd;

    private String tel;
    
}
