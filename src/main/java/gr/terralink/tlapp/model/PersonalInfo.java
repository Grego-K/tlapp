package gr.terralink.tlapp.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
@Table(name = "personal_information")
public class PersonalInfo extends AbstractEntity {

    @Column(unique = true, length = 11)
    private String amka;

    @Column(unique = true, length = 20)
    private String identityNumber;

    private String placeOfBirth;

    private String municipalityOfRegistration;

    @OneToOne(mappedBy = "personalInfo", fetch = FetchType.LAZY)
    private Farmer farmer;

    // Σημείωση: Το πεδίο amkaFile (Attachment) θα προστεθεί όταν υλοποιήσουμε την οντότητα συνημμένων.
}