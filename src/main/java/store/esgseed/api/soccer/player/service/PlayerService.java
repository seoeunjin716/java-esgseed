package store.esgseed.api.soccer.player.service;

import store.esgseed.api.common.domain.Messenger;
import store.esgseed.api.soccer.player.domain.PlayerDTO;

public interface PlayerService {
    Messenger save(PlayerDTO player);
    Messenger delete(String playerId);
    Messenger update(PlayerDTO player);
    Messenger findById(String playerId);
    Messenger findAll();
}
