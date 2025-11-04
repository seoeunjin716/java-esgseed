package store.esgseed.api.emission.controller;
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
import store.esgseed.api.emission.domain.EmissionDTO;
import store.esgseed.api.emission.service.EmissionService;

@RestController
@RequestMapping("/emissions")
@RequiredArgsConstructor
public class EmissionController {

    private final EmissionService emissionService;

    @PostMapping("")
    public Messenger save(@RequestBody EmissionDTO emission) {
        return emissionService.save(emission);
    }

    @DeleteMapping("/{id}")
    public Messenger delete(@PathVariable Long id) {
        return emissionService.delete(id);
    }

    @PutMapping("/{id}")
    public Messenger update(@RequestBody EmissionDTO emission) {
        return emissionService.update(emission);
    }

    @GetMapping("/id/{id}")
    public Messenger findbyId(@PathVariable Long id) {
        return emissionService.findbyId(id);
    }

    @GetMapping("/all")
    public Messenger findAll() {
        return emissionService.findAll();
    }


 
}
