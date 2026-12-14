package online.bobbylinux.players.controller;

import online.bobbylinux.players.dto.CountryRequest;
import online.bobbylinux.players.entity.Country;
import online.bobbylinux.players.services.CountryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/countries")
public class CountryController {
    private final CountryService service;

    public CountryController(CountryService service) { this.service = service; }

    @GetMapping
    public List<Country> findAll(@RequestParam(required = false) String name) {
        return service.findAll(name);
    }

    @GetMapping("/{id}")
    public Country findById(@PathVariable Long id) { return service.findById(id); }

    @PostMapping
    public ResponseEntity<Country> create(@RequestBody CountryRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(toEntity(request)));
    }

    @PutMapping("/{id}")
    public Country update(@PathVariable Long id, @RequestBody CountryRequest request) {
        return service.update(id, toEntity(request));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }

    private Country toEntity(CountryRequest request) {
        Country country = new Country();
        country.setIsoCode(request.getIsoCode());
        country.setName(request.getName());
        country.setValidFrom(request.getValidFrom());
        country.setValidTo(request.getValidTo());
        return country;
    }
}
