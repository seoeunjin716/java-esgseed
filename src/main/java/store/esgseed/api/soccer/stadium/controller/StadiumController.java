package store.esgseed.api.soccer.stadium.controller;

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
import store.esgseed.api.soccer.stadium.domain.StadiumDTO;
import store.esgseed.api.soccer.stadium.service.StadiumService;

@RestController
@RequestMapping("/stadiums")
@RequiredArgsConstructor
public class StadiumController {

    private final StadiumService stadiumService;

    @PostMapping("")
    public Messenger save(@RequestBody StadiumDTO stadium) {
        return stadiumService.save(stadium);
    }

    @DeleteMapping("/{stadiumId}")
    public Messenger delete(@PathVariable String stadiumId) {
        return stadiumService.delete(stadiumId);
    }

    @PutMapping("/{stadiumId}")
    public Messenger update(@RequestBody StadiumDTO stadium) {
        return stadiumService.update(stadium);
    }

    @GetMapping("/id/{stadiumId}")
    public Messenger findById(@PathVariable String stadiumId) {
        return stadiumService.findById(stadiumId);
    }

    @GetMapping("/all")
    public Messenger findAll() {
        return stadiumService.findAll();
    }
}
