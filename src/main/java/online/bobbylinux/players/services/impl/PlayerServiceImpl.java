package online.bobbylinux.players.services.impl;

import online.bobbylinux.players.entity.Player;
import online.bobbylinux.players.repository.PlayerRepository;
import online.bobbylinux.players.services.PlayerService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.time.Instant;

@Service
public class PlayerServiceImpl implements PlayerService {

    private final PlayerRepository repository;

    public PlayerServiceImpl(PlayerRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Player> findAll() {
        return repository.findAll();
    }

    @Override
    public Player findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Player not found: " + id));
    }

    @Override
    public Player create(Player player) {
        Instant now = Instant.now();
        player.setCreated(now);
        player.setUpdated(now);
        return repository.save(player);
    }

    @Override
    public Player update(Long id, Player player) {
        Player current = findById(id);
        current.setFirstName(player.getFirstName());
        current.setLastName(player.getLastName());
        current.setBirthday(player.getBirthday());
        current.setDeathDate(player.getDeathDate());
        current.setPlaceOfBirth(player.getPlaceOfBirth());
        current.setMainHand(player.getMainHand());
        current.setUpdated(Instant.now());
        return repository.save(current);
    }

    @Override
    public void delete(Long id) {
        repository.delete(findById(id));
    }
}
