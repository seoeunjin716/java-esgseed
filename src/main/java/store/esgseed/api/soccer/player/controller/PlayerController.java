package store.esgseed.api.soccer.player.controller;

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
import store.esgseed.api.soccer.player.domain.PlayerDTO;
import store.esgseed.api.soccer.player.service.PlayerService;

@RestController
@RequestMapping("/players")
@RequiredArgsConstructor
public class PlayerController {

    private final PlayerService playerService;

    @PostMapping("")
    public Messenger save(@RequestBody PlayerDTO player) {
        return playerService.save(player);
    }

    @DeleteMapping("/{playerId}")
    public Messenger delete(@PathVariable String playerId) {
        return playerService.delete(playerId);
    }

    @PutMapping("/{playerId}")
    public Messenger update(@RequestBody PlayerDTO player) {
        return playerService.update(player);
    }

    @GetMapping("/id/{playerId}")
    public Messenger findById(@PathVariable String playerId) {
        return playerService.findById(playerId);
    }

    @GetMapping("/all")
    public Messenger findAll() {
        return playerService.findAll();
    }
}
