package store.esgseed.api.soccer.team.service;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import store.esgseed.api.common.domain.Messenger;
import store.esgseed.api.soccer.team.domain.TeamDTO;
import store.esgseed.api.soccer.team.domain.Team;
import store.esgseed.api.soccer.team.repository.TeamRepository;

@Service
@RequiredArgsConstructor
public class TeamServiceImpl implements TeamService {

    private final TeamRepository teamRepository;

    @Override
    public Messenger save(TeamDTO team) {
        Team entity = new Team();
        entity.setRegionName(team.getRegionName());
        entity.setTeamName(team.getTeamName());
        entity.setETeamName(team.getETeamName());
        entity.setOrigYyyy(team.getOrigYyyy());
        entity.setZipCode1(team.getZipCode1());
        entity.setZipCode2(team.getZipCode2());
        entity.setAddress(team.getAddress());
        entity.setDdd(team.getDdd());
        entity.setTel(team.getTel());
        entity.setFax(team.getFax());
        entity.setHomepage(team.getHomepage());
        entity.setOwner(team.getOwner());
        teamRepository.save(entity);
        return Messenger.builder().code(200).message("성공").build();
    }

    @Override
    public Messenger delete(Long id) {
        teamRepository.deleteById(id);
        return Messenger.builder().code(200).message("성공").build();
    }

    @Override
    public Messenger update(TeamDTO team) {
        Team entity = new Team();
        entity.setRegionName(team.getRegionName());
        entity.setTeamName(team.getTeamName());
        entity.setETeamName(team.getETeamName());
        entity.setOrigYyyy(team.getOrigYyyy());
        entity.setZipCode1(team.getZipCode1());
        entity.setZipCode2(team.getZipCode2());
        entity.setAddress(team.getAddress());
        entity.setDdd(team.getDdd());
        entity.setTel(team.getTel());
        entity.setFax(team.getFax());
        entity.setHomepage(team.getHomepage());
        entity.setOwner(team.getOwner());
        teamRepository.save(entity);
        return Messenger.builder().code(200).message("성공").build();
    }

    @Override
    public Messenger findById(Long id) {
        teamRepository.findById(id);
        return Messenger.builder().code(200).message("성공").build();
    }

    @Override
    public Messenger findAll() {
        teamRepository.findAll();
        return Messenger.builder().code(200).message("성공").build();
    }
}
