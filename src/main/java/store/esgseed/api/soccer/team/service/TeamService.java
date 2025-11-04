package store.esgseed.api.soccer.team.service;

import store.esgseed.api.common.domain.Messenger;
import store.esgseed.api.soccer.team.domain.TeamDTO;

public interface TeamService {
    Messenger save(TeamDTO team);
    Messenger delete(String teamId);
    Messenger update(TeamDTO team);
    Messenger findById(String teamId);
    Messenger findAll();
}
