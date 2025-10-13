package com.aui.aui.entities.Animal;

import com.aui.aui.entities.Farmer.Farmer;
import jakarta.persistence.*;
import lombok.*;
import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name="animals")
public class Animal implements Comparable<Animal>{
    @Id
    private UUID uuid;

    @Column(name="species")
    private Species species;

    @Column(name="weight")
    private float weight;

    @Column(name="age")
    private int age;

    @ManyToOne
    @JoinColumn(name="farmer")
    private Farmer owner;

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append(this.species);
        builder.append(", ");
        builder.append(this.weight);
        builder.append(", ");
        builder.append(this.age);
        builder.append(", ");
        builder.append(this.owner.getName());
        return builder.toString();
    }

    @Override
    public int compareTo(Animal o) {
        return Float.compare(this.weight, o.weight);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Animal animal = (Animal) o;
        return uuid.equals(animal.uuid);
    }

    @Override
    public int hashCode() {
        return Objects.hash(species, weight, age, owner);
    }
}
