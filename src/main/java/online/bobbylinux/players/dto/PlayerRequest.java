package online.bobbylinux.players.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
public class PlayerRequest {

    private String firstName;
    private String lastName;
    private LocalDate birthday;
    private LocalDate deathDate;
    private Long placeOfBirthCountryId;
    private String mainHand;
}
