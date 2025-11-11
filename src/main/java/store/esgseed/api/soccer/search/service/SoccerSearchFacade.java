package store.esgseed.api.soccer.search.service;

import store.esgseed.api.common.domain.Messenger;

public interface SoccerSearchFacade {
    Messenger findByKeyword(String keyword);
}

