package store.esgseed.api.soccer.stadium.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import store.esgseed.api.soccer.stadium.domain.StadiumEntity;

@Repository
public interface StadiumRepository extends JpaRepository<StadiumEntity, String> {
}
