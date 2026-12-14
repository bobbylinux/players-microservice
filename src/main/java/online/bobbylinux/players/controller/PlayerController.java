package online.bobbylinux.players.controller;

import online.bobbylinux.players.dto.PlayerRequest;
import online.bobbylinux.players.entity.Player;
import online.bobbylinux.players.services.CountryService;
import online.bobbylinux.players.services.PlayerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/players")
public class PlayerController {
    private final PlayerService service;
    private final CountryService countryService;

    public PlayerController(PlayerService service, CountryService countryService) {
        this.service = service;
        this.countryService = countryService;
    }

    @GetMapping
    public List<Player> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Player findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public ResponseEntity<Player> create(@RequestBody PlayerRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(toEntity(request)));
    }

    @PutMapping("/{id}")
    public Player update(@PathVariable Long id, @RequestBody PlayerRequest request) {
        return service.update(id, toEntity(request));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    private Player toEntity(PlayerRequest request) {
        Player player = new Player();
        player.setFirstName(request.getFirstName());
        player.setLastName(request.getLastName());
        player.setBirthday(request.getBirthday());
        player.setDeathDate(request.getDeathDate());
        player.setPlaceOfBirth(countryService.findById(request.getPlaceOfBirthCountryId()));
        player.setMainHand(Player.MainHand.valueOf(request.getMainHand()));
        return player;
    }
}
