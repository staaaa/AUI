package com.aui.category.entities;

import jakarta.persistence.*;
import lombok.*;
import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "farmers")
public class Farmer implements Comparable<Farmer> {

    @Id
    private UUID uuid;

    @Column(name="name")
    private String name;

    @Column(name="age")
    private int age;

    // Removed animals list as this service only manages categories

    //Text representation
    @Override
    public String toString() {
        return "Farmer " + this.name + ", at age " + this.age;
    }

    //Compare by UUID
    @Override
    public boolean equals(Object obj) {
        if(this == obj) return true;
        if(obj == null || getClass() != obj.getClass()) return false;
        Farmer farmer = (Farmer) obj;
        return uuid.equals(farmer.uuid);
    }

    //Compare by name (lexicographic)
    @Override
    public int compareTo(Farmer o) {
        return this.name.compareTo(o.name);
    }

    //Hash code for hash collections
    @Override
    public int hashCode() {
        return Objects.hash(this.name);
    }
}
