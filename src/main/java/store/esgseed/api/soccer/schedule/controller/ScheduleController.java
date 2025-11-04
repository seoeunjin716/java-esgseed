package store.esgseed.api.soccer.schedule.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import store.esgseed.api.common.domain.Messenger;
import store.esgseed.api.soccer.schedule.domain.ScheduleDTO;
import store.esgseed.api.soccer.schedule.service.ScheduleService;

@RestController
@RequestMapping("/schedules")
@RequiredArgsConstructor
public class ScheduleController {

    private final ScheduleService scheduleService;

    @PostMapping("")
    public Messenger save(@RequestBody ScheduleDTO schedule) {
        return scheduleService.save(schedule);
    }

    @DeleteMapping("/{scheDate}")
    public Messenger delete(@PathVariable String scheDate) {
        return scheduleService.delete(scheDate);
    }

    @PutMapping("/{scheDate}")
    public Messenger update(@RequestBody ScheduleDTO schedule) {
        return scheduleService.update(schedule);
    }

    @GetMapping("/id/{scheDate}")
    public Messenger findById(@PathVariable String scheDate) {
        return scheduleService.findById(scheDate);
    }

    @GetMapping("/all")
    public Messenger findAll() {
        return scheduleService.findAll();
    }
}
