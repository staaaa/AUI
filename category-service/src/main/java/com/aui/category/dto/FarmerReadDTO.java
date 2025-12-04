package com.aui.category.dto;

import com.aui.category.entities.Farmer;
import lombok.*;

import java.io.Serializable;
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

    public static FarmerReadDTO from(Farmer f) {
        return new FarmerReadDTO(f.getUuid(), f.getName(), f.getAge());
    }

    @Override
    public int compareTo(FarmerReadDTO o) {
        return this.name.compareTo(o.name);
    }
}
