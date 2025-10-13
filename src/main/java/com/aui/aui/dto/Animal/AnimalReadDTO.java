package com.aui.aui.dto.Animal;

import com.aui.aui.entities.Animal.Animal;
import lombok.*;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
@ToString
public class AnimalReadDTO implements Serializable, Comparable<AnimalReadDTO> {
    private UUID uuid;
    private int age;
    private float weight;
    private String owner_name;
    private String species;

    public static AnimalReadDTO from(Animal a) {
        return new AnimalReadDTO(a.getUuid(),a.getAge(), a.getWeight(), a.getOwner().getName(), a.getSpecies().toString());
    }

    @Override
    public int compareTo(AnimalReadDTO o) {
        if (Objects.isNull(o)) {
            return 1;
        }
        return this.compareTo(o);
    }
}

