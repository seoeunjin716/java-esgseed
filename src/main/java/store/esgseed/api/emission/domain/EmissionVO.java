package store.esgseed.api.emission.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class EmissionVO {
    
    private String site;
    private Double scope1Tco2e;
    private Double scope2Tco2e;
    private Double totalScope12Tco2e;
    private Double scope3Tco2e;

}
