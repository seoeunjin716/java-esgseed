package store.esgseed.api.soccer.stadium.service;

import store.esgseed.api.common.domain.Messenger;
import store.esgseed.api.soccer.stadium.domain.StadiumDTO;

public interface StadiumService {
    Messenger save(StadiumDTO stadium);
    Messenger delete(Long id);
    Messenger update(StadiumDTO stadium);
    Messenger findById(Long id);
    Messenger findAll();
}




