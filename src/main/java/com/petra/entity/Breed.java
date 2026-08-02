package com.petra.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.petra.enums.ClimateSuitability;
import com.petra.enums.YesNo;
@Entity
@Table(name = "breed")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Breed {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "breed_id")
    private int breedId;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private PetCategory category;

    @Column(name = "breed_name")
    private String breedName;

    private String temperament;

    @Enumerated(EnumType.STRING)
    @Column(name = "climate_suitability")
    private ClimateSuitability climateSuitability;

    @Enumerated(EnumType.STRING)
    @Column(name = "suitable_for_first_time_owner")
    private YesNo suitableForFirstTimeOwner;

    @Enumerated(EnumType.STRING)
    @Column(name = "apartment_friendly")
    private YesNo apartmentFriendly;

    @Enumerated(EnumType.STRING)
    @Column(name = "good_with_children")
    private YesNo goodWithChildren;

    @Enumerated(EnumType.STRING)
    @Column(name = "good_with_other_pets")
    private YesNo goodWithOtherPets;

    @Column(name = "min_price")
    private double minPrice;

    @Column(name = "max_price")
    private double maxPrice;

    @Column(name = "estimated_monthly_cost")
    private double estimatedMonthlyCost;

    @Column(name = "breed_image")
    private String breedImage;

    @Column(name = "min_lifespan_years")
    private int minLifespanYears;

    @Column(name = "max_lifespan_years")
    private int maxLifespanYears;
    
    public int getBreedId() {
        return breedId;
    }

    public String getBreedName() {
        return breedName;
    }
    public void setBreedName(String breedName) {
        this.breedName = breedName;
    }
}