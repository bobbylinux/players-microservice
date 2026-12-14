package online.bobbylinux.players.services;

import online.bobbylinux.players.entity.Player;

import java.util.List;

public interface PlayerService {

    List<Player> findAll();

    Player findById(Long id);

    Player create(Player player);

    Player update(Long id, Player player);

    void delete(Long id);
}
