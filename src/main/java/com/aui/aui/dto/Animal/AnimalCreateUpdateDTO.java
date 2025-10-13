package com.aui.aui.dto.Animal;

import com.aui.aui.entities.Animal.Animal;
import com.aui.aui.entities.Animal.Species;
import com.aui.aui.exceptionHandlers.customValidation.ValidEnum;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.io.Serializable;
import java.util.Objects;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
@ToString
@Builder
public class AnimalCreateUpdateDTO implements Serializable, Comparable<AnimalCreateUpdateDTO>{
    @NotNull
    @Min(0)
    private int age;

    @NotNull
    @Min(0)
    private float weight;

    @NotBlank
    private String species;

    @NotBlank
    @ValidEnum(enumClass = Species.class)
    private String ownerName;

    public static AnimalCreateUpdateDTO from(Animal a) {
        return new AnimalCreateUpdateDTO(a.getAge(),a.getWeight(),a.getSpecies().toString(),a.getOwner().getName());
    }

    @Override
    public int compareTo(AnimalCreateUpdateDTO o) {
        if (Objects.isNull(o)) {
            return 1;
        }
        return this.compareTo(o);
    }
}
