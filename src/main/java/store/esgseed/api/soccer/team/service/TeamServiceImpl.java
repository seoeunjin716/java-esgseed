package store.esgseed.api.soccer.team.service;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import store.esgseed.api.common.domain.Messenger;
import store.esgseed.api.soccer.team.domain.TeamDTO;
import store.esgseed.api.soccer.team.domain.TeamEntity;
import store.esgseed.api.soccer.team.repository.TeamRepository;

@Service
@RequiredArgsConstructor
public class TeamServiceImpl implements TeamService {

    private final TeamRepository teamRepository;

    @Override
    public Messenger save(TeamDTO team) {
        TeamEntity entity = new TeamEntity();
        entity.setTeamId(team.getTeamId());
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
        entity.setStadiumId(team.getStadiumId());
        teamRepository.save(entity);
        return Messenger.builder().code(200).message("성공").build();
    }

    @Override
    public Messenger delete(String teamId) {
        // 현재 TeamEntity의 @Id는 Long id 이므로 teamId로는 직접 삭제할 수 없음
        // 단순 구현: 전체 조회 후 teamId가 일치하는 레코드 삭제
        teamRepository.findAll().stream()
                .filter(e -> teamId.equals(e.getTeamId()))
                .forEach(teamRepository::delete);
        return Messenger.builder().code(200).message("성공").build();
    }

    @Override
    public Messenger update(TeamDTO team) {
        TeamEntity entity = new TeamEntity();
        entity.setTeamId(team.getTeamId());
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
        entity.setStadiumId(team.getStadiumId());
        teamRepository.save(entity);
        return Messenger.builder().code(200).message("성공").build();
    }

    @Override
    public Messenger findById(String teamId) {
        teamRepository.findAll().stream()
                .filter(e -> teamId.equals(e.getTeamId()))
                .findFirst();
        return Messenger.builder().code(200).message("성공").build();
    }

    @Override
    public Messenger findAll() {
        teamRepository.findAll();
        return Messenger.builder().code(200).message("성공").build();
    }
}
