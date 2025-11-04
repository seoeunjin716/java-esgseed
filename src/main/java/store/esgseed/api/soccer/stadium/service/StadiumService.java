package store.esgseed.api.soccer.stadium.service;

import store.esgseed.api.common.domain.Messenger;
import store.esgseed.api.soccer.stadium.domain.StadiumDTO;

public interface StadiumService {
    Messenger save(StadiumDTO stadium);
    Messenger delete(String stadiumId);
    Messenger update(StadiumDTO stadium);
    Messenger findById(String stadiumId);
    Messenger findAll();
}
