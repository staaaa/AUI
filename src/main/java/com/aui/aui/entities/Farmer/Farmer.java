package com.aui.aui.entities.Farmer;

import com.aui.aui.entities.Animal.Animal;
import jakarta.persistence.*;
import lombok.*;
import java.util.*;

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

    @OneToMany(mappedBy = "owner", cascade = CascadeType.REMOVE)
    private List<Animal> animals;

    public void AddAnimal(Animal animal){
        animal.setOwner(this);
        animals.add(animal);
    }

    //Text representation
    @Override
    public String toString() {
        StringBuilder farmer = new StringBuilder("Farmer " + this.name + ", at age " + this.age + " has those animals:\n");
        for (Animal animal : animals) {
            farmer.append(animal.toString()).append("\n");
        }
        return farmer.toString();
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