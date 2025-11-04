package store.esgseed.api.soccer.player.service;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import store.esgseed.api.common.domain.Messenger;
import store.esgseed.api.soccer.player.domain.PlayerDTO;
import store.esgseed.api.soccer.player.domain.PlayerEntity;
import store.esgseed.api.soccer.player.repository.PlayerRepository;

@Service
@RequiredArgsConstructor
public class PlayerServiceImpl implements PlayerService {

    private final PlayerRepository playerRepository;

    @Override
    public Messenger save(PlayerDTO player) {
        PlayerEntity entity = new PlayerEntity();
        entity.setPlayerId(player.getPlayerId());
        entity.setPlayerName(player.getPlayerName());
        entity.setEPlayerName(player.getEPlayerName());
        entity.setNickname(player.getNickname());
        entity.setJoinYyyy(player.getJoinYyyy());
        entity.setPosition(player.getPosition());
        entity.setBackNo(player.getBackNo());
        entity.setNation(player.getNation());
        entity.setBirthDate(player.getBirthDate());
        entity.setSolar(player.getSolar());
        entity.setHeight(player.getHeight());
        entity.setWeight(player.getWeight());
        entity.setTeamId(player.getTeamId());
        playerRepository.save(entity);
        return Messenger.builder().code(200).message("성공").build();
    }

    @Override
    public Messenger delete(String playerId) {
        playerRepository.deleteById(playerId);
        return Messenger.builder().code(200).message("성공").build();
    }

    @Override
    public Messenger update(PlayerDTO player) {
        PlayerEntity entity = new PlayerEntity();
        entity.setPlayerId(player.getPlayerId());
        entity.setPlayerName(player.getPlayerName());
        entity.setEPlayerName(player.getEPlayerName());
        entity.setNickname(player.getNickname());
        entity.setJoinYyyy(player.getJoinYyyy());
        entity.setPosition(player.getPosition());
        entity.setBackNo(player.getBackNo());
        entity.setNation(player.getNation());
        entity.setBirthDate(player.getBirthDate());
        entity.setSolar(player.getSolar());
        entity.setHeight(player.getHeight());
        entity.setWeight(player.getWeight());
        entity.setTeamId(player.getTeamId());
        playerRepository.save(entity);
        return Messenger.builder().code(200).message("성공").build();
    }

    @Override
    public Messenger findById(String playerId) {
        playerRepository.findById(playerId);
        return Messenger.builder().code(200).message("성공").build();
    }

    @Override
    public Messenger findAll() {
        playerRepository.findAll();
        return Messenger.builder().code(200).message("성공").build();
    }
}
