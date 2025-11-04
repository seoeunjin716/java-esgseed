package store.esgseed.api.emission.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import store.esgseed.api.emission.domain.EmissionEntity;

@Repository
public interface EmissionRepository extends JpaRepository<EmissionEntity, Long> {
}
