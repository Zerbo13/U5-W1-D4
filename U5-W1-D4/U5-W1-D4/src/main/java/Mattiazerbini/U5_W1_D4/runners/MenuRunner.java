package Mattiazerbini.U5_W1_D4.runners;

import Mattiazerbini.U5_W1_D4.entities.Drink;
import Mattiazerbini.U5_W1_D4.entities.Pizza;
import Mattiazerbini.U5_W1_D4.entities.Topping;
import Mattiazerbini.U5_W1_D4.repositories.DrinkRepository;
import Mattiazerbini.U5_W1_D4.repositories.PizzaRepository;
import Mattiazerbini.U5_W1_D4.repositories.ToppingRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

@Component
public class MenuRunner implements ApplicationRunner {

    private final PizzaRepository pizzaRepo;
    private final ToppingRepository toppingRepo;
    private final DrinkRepository drinkRepo;
    private final ApplicationContext ctx;

    public MenuRunner(PizzaRepository pizzaRepo, ToppingRepository toppingRepo, DrinkRepository drinkRepo, ApplicationContext ctx) {
        this.pizzaRepo = pizzaRepo;
        this.toppingRepo = toppingRepo;
        this.drinkRepo = drinkRepo;
        this.ctx = ctx;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        Topping mozzarella = ctx.getBean("mozzarella", Topping.class);
        Topping pomodoro = ctx.getBean("pomodoro", Topping.class);
        Pizza margherita = ctx.getBean("margherita",Pizza.class);
        Drink acqua = ctx.getBean("acqua", Drink.class);

        toppingRepo.save(mozzarella);
        System.out.println("Topping"+ mozzarella.getNome() +"salvato ");

        toppingRepo.save(pomodoro);
        System.out.println("Topping"+ pomodoro.getNome() +"salvato ");

        pizzaRepo.save(margherita);
        System.out.println("Pizza"+ margherita.getNome() +"salvato ");

        drinkRepo.save(acqua);
        System.out.println("Drink"+ acqua.getNome() +"salvato ");
    }
}
