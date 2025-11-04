package store.esgseed.api.emission.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "emissions")
public class EmissionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String site;
    private Double scope1Tco2e;
    private Double scope2Tco2e;
    private Double totalScope12Tco2e;
    private Double scope3Tco2e;
}
