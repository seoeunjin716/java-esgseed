package store.esgseed.api.soccer.stadium.service;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import store.esgseed.api.common.domain.Messenger;
import store.esgseed.api.soccer.stadium.domain.StadiumDTO;
import store.esgseed.api.soccer.stadium.domain.Stadium;
import store.esgseed.api.soccer.stadium.repository.StadiumRepository;

@Service
@RequiredArgsConstructor
public class StadiumServiceImpl implements StadiumService {

    private final StadiumRepository stadiumRepository;

    @Override
    public Messenger save(StadiumDTO stadium) {
        Stadium entity = new Stadium();

        entity.setStadiumName(stadium.getStadiumName());
        entity.setHometeamUk(stadium.getHometeamUk());
        entity.setSeatCount(stadium.getSeatCount());
        entity.setAddress(stadium.getAddress());
        entity.setDdd(stadium.getDdd());
        entity.setTel(stadium.getTel());
        stadiumRepository.save(entity);
        return Messenger.builder().code(200).message("성공").build();
    }

    @Override
    public Messenger delete(Long id) {
        stadiumRepository.deleteById(id);
        return Messenger.builder().code(200).message("성공").build();
    }

    @Override
    public Messenger update(StadiumDTO stadium) {
        Stadium entity = new Stadium();
        entity.setStadiumName(stadium.getStadiumName());
        entity.setHometeamUk(stadium.getHometeamUk());
        entity.setSeatCount(stadium.getSeatCount());
        entity.setAddress(stadium.getAddress());
        entity.setDdd(stadium.getDdd());
        entity.setTel(stadium.getTel());
        stadiumRepository.save(entity);
        return Messenger.builder().code(200).message("성공").build();
    }

    @Override
    public Messenger findById(Long id) {
        stadiumRepository.findById(id);
        return Messenger.builder().code(200).message("성공").build();
    }

    @Override
    public Messenger findAll() {
        stadiumRepository.findAll();
        return Messenger.builder().code(200).message("성공").build();
    }
}
