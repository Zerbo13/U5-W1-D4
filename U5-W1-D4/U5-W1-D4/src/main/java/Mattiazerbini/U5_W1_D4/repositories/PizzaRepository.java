package Mattiazerbini.U5_W1_D4.repositories;

import Mattiazerbini.U5_W1_D4.entities.Pizza;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PizzaRepository extends JpaRepository<Pizza, Long> {
}
