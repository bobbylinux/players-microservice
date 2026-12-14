package online.bobbylinux.players.services;

import online.bobbylinux.players.entity.Country;

import java.util.List;

public interface CountryService {

    List<Country> findAll(String name);

    Country findById(Long id);

    Country create(Country country);

    Country update(Long id, Country country);

    void delete(Long id);
}
