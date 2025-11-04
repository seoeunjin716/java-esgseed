package store.esgseed.api.soccer.team.controller;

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
import store.esgseed.api.soccer.team.domain.TeamDTO;
import store.esgseed.api.soccer.team.service.TeamService;

@RestController
@RequestMapping("/teams")
@RequiredArgsConstructor
public class TeamController {

    private final TeamService teamService;

    @PostMapping("")
    public Messenger save(@RequestBody TeamDTO team) {
        return teamService.save(team);
    }

    @DeleteMapping("/{teamId}")
    public Messenger delete(@PathVariable String teamId) {
        return teamService.delete(teamId);
    }

    @PutMapping("/{teamId}")
    public Messenger update(@RequestBody TeamDTO team) {
        return teamService.update(team);
    }

    @GetMapping("/id/{teamId}")
    public Messenger findById(@PathVariable String teamId) {
        return teamService.findById(teamId);
    }

    @GetMapping("/all")
    public Messenger findAll() {
        return teamService.findAll();
    }
}
