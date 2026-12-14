package online.bobbylinux.players.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
public class CountryRequest {

    private String isoCode;
    private String name;
    private LocalDate validFrom;
    private LocalDate validTo;
}
