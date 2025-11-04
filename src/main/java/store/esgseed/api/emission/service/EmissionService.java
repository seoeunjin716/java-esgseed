package store.esgseed.api.emission.service;

import java.util.List;

import store.esgseed.api.common.domain.Messenger;
import store.esgseed.api.emission.domain.EmissionDTO;

public interface EmissionService {
    Messenger save(EmissionDTO emission);
    Messenger delete(Long id);
    Messenger update(EmissionDTO emission);
    Messenger findbyId(Long id);
    Messenger findAll();
    
}
