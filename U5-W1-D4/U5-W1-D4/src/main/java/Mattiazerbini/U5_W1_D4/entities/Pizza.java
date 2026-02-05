package Mattiazerbini.U5_W1_D4.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pizza")
@Getter
@Setter
@NoArgsConstructor
@ToString(exclude = "toppings")
public class Pizza {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private double prezzo;

    @ManyToMany
    @JoinTable(
            name = "pizze_toppings",
            joinColumns = @JoinColumn(name = "pizza_id"),
            inverseJoinColumns = @JoinColumn(name = "topping_id")
    )
    private List<Topping> toppings = new ArrayList<>();


    public Pizza(String nome, double prezzo) {
        this.nome = nome;
        this.prezzo = prezzo;
    }

}
