package online.bobbylinux.players.services.impl;

import online.bobbylinux.players.entity.Country;
import online.bobbylinux.players.repository.CountryRepository;
import online.bobbylinux.players.services.CountryService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.time.LocalDate;

@Service
public class CountryServiceImpl implements CountryService {

    private final CountryRepository repository;

    public CountryServiceImpl(CountryRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Country> findAll(String name) {
        return name == null || name.isBlank()
                ? repository.findAll()
                : repository.findByNameContainingIgnoreCase(name);
    }

    @Override
    public Country findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Country not found: " + id));
    }

    @Override
    public Country create(Country country) {
        if (country.getValidFrom() == null) {
            country.setValidFrom(LocalDate.now());
        }
        return repository.save(country);
    }

    @Override
    public Country update(Long id, Country country) {
        Country current = findById(id);
        current.setIsoCode(country.getIsoCode());
        current.setName(country.getName());
        current.setValidFrom(country.getValidFrom());
        current.setValidTo(country.getValidTo());
        return repository.save(current);
    }

    @Override
    public void delete(Long id) {
        repository.delete(findById(id));
    }
}
