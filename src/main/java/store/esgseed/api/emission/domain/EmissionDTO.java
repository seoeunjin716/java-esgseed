package store.esgseed.api.emission.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmissionDTO {
    private String site;
    private Double scope1Tco2e;
    private Double scope2Tco2e;
    private Double totalScope12Tco2e;
    private Double scope3Tco2e;
}
