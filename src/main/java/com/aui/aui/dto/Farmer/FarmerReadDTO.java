package com.aui.aui.dto.Farmer;

import com.aui.aui.dto.Animal.AnimalReadDTO;
import com.aui.aui.entities.Animal.Animal;
import com.aui.aui.entities.Farmer.Farmer;
import lombok.*;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode
public final class FarmerReadDTO implements Serializable, Comparable<FarmerReadDTO> {
    private UUID uuid;
    private String name;
    private int age;
    private List<AnimalReadDTO> animals;

    public static FarmerReadDTO from(Farmer f) {
        List<Animal> ani = f.getAnimals();
        List<AnimalReadDTO> animals = new ArrayList<>();
        for (Animal a : ani) {
            animals.add(AnimalReadDTO.from(a));
        }
        return new FarmerReadDTO(f.getUuid(), f.getName(), f.getAge(), animals);
    }

    @Override
    public int compareTo(FarmerReadDTO o) {
        return this.name.compareTo(o.name);
    }
}