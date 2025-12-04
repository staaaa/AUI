package com.aui.element.dto;

import lombok.*;
import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FarmerCreateUpdateDTO implements Serializable {
    private String name;
    private int age;
}
