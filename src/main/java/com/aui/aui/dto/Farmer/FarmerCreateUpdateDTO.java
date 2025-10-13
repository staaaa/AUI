package com.aui.aui.dto.Farmer;

import com.aui.aui.entities.Farmer.Farmer;
import lombok.*;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class FarmerCreateUpdateDTO implements Serializable, Comparable<FarmerCreateUpdateDTO> {
    private String name;
    private int age;

    public static FarmerCreateUpdateDTO from(Farmer f) {
        return new FarmerCreateUpdateDTO(f.getName(), f.getAge());
    }
    @Override
    public int compareTo(FarmerCreateUpdateDTO o) {
        return 0;
    }
}
