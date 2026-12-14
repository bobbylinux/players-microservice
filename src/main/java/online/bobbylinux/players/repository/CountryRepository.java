package online.bobbylinux.players.repository;

import online.bobbylinux.players.entity.Country;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CountryRepository extends JpaRepository<Country, Long> {

    List<Country> findByNameContainingIgnoreCase(String name);
}
