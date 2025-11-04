package store.esgseed.api.soccer.schedule.service;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import store.esgseed.api.common.domain.Messenger;
import store.esgseed.api.soccer.schedule.domain.ScheduleDTO;
import store.esgseed.api.soccer.schedule.domain.ScheduleEntity;
import store.esgseed.api.soccer.schedule.repository.ScheduleRepository;

@Service
@RequiredArgsConstructor
public class ScheduleServiceImpl implements ScheduleService {

    private final ScheduleRepository scheduleRepository;

    @Override
    public Messenger save(ScheduleDTO schedule) {
        ScheduleEntity entity = new ScheduleEntity();
        entity.setScheDate(schedule.getScheDate());
        entity.setStadiumId(schedule.getStadiumId());
        entity.setGubun(schedule.getGubun());
        entity.setHometeamId(schedule.getHometeamId());
        entity.setAwayteamId(schedule.getAwayteamId());
        entity.setHomeScore(schedule.getHomeScore());
        entity.setAwayScore(schedule.getAwayScore());
        scheduleRepository.save(entity);
        return Messenger.builder().code(200).message("성공").build();
    }

    @Override
    public Messenger delete(String scheDate) {
        scheduleRepository.findAll().stream()
                .filter(e -> scheDate.equals(e.getScheDate()))
                .forEach(scheduleRepository::delete);
        return Messenger.builder().code(200).message("성공").build();
    }

    @Override
    public Messenger update(ScheduleDTO schedule) {
        ScheduleEntity entity = new ScheduleEntity();
        entity.setScheDate(schedule.getScheDate());
        entity.setStadiumId(schedule.getStadiumId());
        entity.setGubun(schedule.getGubun());
        entity.setHometeamId(schedule.getHometeamId());
        entity.setAwayteamId(schedule.getAwayteamId());
        entity.setHomeScore(schedule.getHomeScore());
        entity.setAwayScore(schedule.getAwayScore());
        scheduleRepository.save(entity);
        return Messenger.builder().code(200).message("성공").build();
    }

    @Override
    public Messenger findById(String scheDate) {
        scheduleRepository.findAll().stream()
                .filter(e -> scheDate.equals(e.getScheDate()))
                .findFirst();
        return Messenger.builder().code(200).message("성공").build();
    }

    @Override
    public Messenger findAll() {
        scheduleRepository.findAll();
        return Messenger.builder().code(200).message("성공").build();
    }
}
