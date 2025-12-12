package pl.kurs.dictoniares.model;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Entity
@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode(of = "name")
public class Dictionary {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(unique = true)
    private String name;

    @OneToMany(mappedBy = "dictionary", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE})
    private Set<DictionaryValue> values = new HashSet<>();

    public Dictionary(String name) {
        this.name = name;
    }

    public Dictionary(String name, Set<String> launchValues) {
        this.name = name;
        this.values = launchValues.stream().map(v -> new DictionaryValue(v, this)).collect(Collectors.toSet());
    }

    public void addValues(Set<String> launchValues) {
        this.values = launchValues.stream().map(v -> new DictionaryValue(v, this)).collect(Collectors.toSet());
    }
}