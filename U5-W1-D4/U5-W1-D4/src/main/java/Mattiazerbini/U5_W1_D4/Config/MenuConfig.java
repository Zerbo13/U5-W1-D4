package Mattiazerbini.U5_W1_D4.Config;

import Mattiazerbini.U5_W1_D4.entities.Drink;
import Mattiazerbini.U5_W1_D4.entities.Pizza;
import Mattiazerbini.U5_W1_D4.entities.Topping;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MenuConfig {

    @Bean
    public Topping mozzarella(){
        return new Topping("Mozzarella", 1.0);
    }

    @Bean
    public Topping pomodoro(){
        return new Topping("Pomodoro", 1.0);
    }

    @Bean
    public Pizza margherita(){
        Pizza pizza =  new Pizza("Margherita", 5.0);
        pizza.getToppings().add(mozzarella());
        pizza.getToppings().add(pomodoro());
        return pizza;
    }

    @Bean
    public Drink acqua(){
        return new Drink("Acqua", 1.50);
    }
}
