package Mattiazerbini.U5_W1_D4.repositories;

import Mattiazerbini.U5_W1_D4.entities.Drink;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DrinkRepository extends JpaRepository<Drink, Long> {
}
