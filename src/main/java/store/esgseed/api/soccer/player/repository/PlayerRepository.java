package store.esgseed.api.soccer.player.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import store.esgseed.api.soccer.player.domain.Player;

@Repository
public interface PlayerRepository extends JpaRepository<Player, Long> {
}
