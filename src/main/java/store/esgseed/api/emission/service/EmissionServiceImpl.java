package store.esgseed.api.emission.service;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import store.esgseed.api.common.domain.Messenger;
import store.esgseed.api.emission.domain.EmissionDTO;
import store.esgseed.api.emission.domain.EmissionEntity;
import store.esgseed.api.emission.repository.EmissionRepository;


@Service
@RequiredArgsConstructor
public class EmissionServiceImpl implements EmissionService {
    
    private final EmissionRepository emissionRepository;

    @Override
    public Messenger save(EmissionDTO emission) {
        EmissionEntity entity = new EmissionEntity();
        entity.setSite(emission.getSite());
        entity.setScope1Tco2e(emission.getScope1Tco2e());
        entity.setScope2Tco2e(emission.getScope2Tco2e());
        entity.setTotalScope12Tco2e(emission.getTotalScope12Tco2e());
        entity.setScope3Tco2e(emission.getScope3Tco2e());
        emissionRepository.save(entity);
        return Messenger.builder().code(200).message("성공").build();
 
    }

    @Override
    public Messenger delete(Long id) {
        emissionRepository.deleteById(id);
        return Messenger.builder().code(200).message("성공").build();
    }

    @Override
    public Messenger update(EmissionDTO emission) {
        EmissionEntity entity = new EmissionEntity();
        entity.setSite(emission.getSite());
        entity.setScope1Tco2e(emission.getScope1Tco2e());
        entity.setScope2Tco2e(emission.getScope2Tco2e());
        entity.setTotalScope12Tco2e(emission.getTotalScope12Tco2e());
        entity.setScope3Tco2e(emission.getScope3Tco2e());
        emissionRepository.save(entity);
        return Messenger.builder().code(200).message("성공").build();
    }

    @Override
    public Messenger findbyId(Long id) {
        emissionRepository.findById(id);
        return Messenger.builder().code(200).message("성공").build();
    }

    @Override
    public Messenger findAll() {
        emissionRepository.findAll();
        return Messenger.builder().code(200).message("성공").build();
    }

   
}
