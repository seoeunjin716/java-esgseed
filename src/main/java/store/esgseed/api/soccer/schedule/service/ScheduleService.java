package store.esgseed.api.soccer.schedule.service;

import store.esgseed.api.common.domain.Messenger;
import store.esgseed.api.soccer.schedule.domain.ScheduleDTO;

public interface ScheduleService {
    Messenger save(ScheduleDTO schedule);
    Messenger delete(Long id);
    Messenger update(ScheduleDTO schedule);
    Messenger findById(Long id);
    Messenger findAll();
}
