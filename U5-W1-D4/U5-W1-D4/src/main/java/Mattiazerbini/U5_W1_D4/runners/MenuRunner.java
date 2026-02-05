package Mattiazerbini.U5_W1_D4.runners;

import Mattiazerbini.U5_W1_D4.entities.Pizza;
import Mattiazerbini.U5_W1_D4.entities.Topping;
import Mattiazerbini.U5_W1_D4.repositories.PizzaRepository;
import Mattiazerbini.U5_W1_D4.repositories.ToppingRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class MenuRunner implements ApplicationRunner {

    private final PizzaRepository pizzaRepo;
    private final ToppingRepository toppingRepo;

    public MenuRunner(PizzaRepository pizzaRepo, ToppingRepository toppingRepo) {
        this.pizzaRepo = pizzaRepo;
        this.toppingRepo = toppingRepo;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        Topping mozzarella = new Topping("Mozzarella", 1.0);
        Topping pomodoro = new Topping("Pomodoro", 1.0);

        toppingRepo.save(mozzarella);
        toppingRepo.save(pomodoro);

        Pizza margherita = new Pizza("Margherita",5.0);
        margherita.getToppings().add(mozzarella);
        margherita.getToppings().add(pomodoro);

        pizzaRepo.save(margherita);
    }
}
