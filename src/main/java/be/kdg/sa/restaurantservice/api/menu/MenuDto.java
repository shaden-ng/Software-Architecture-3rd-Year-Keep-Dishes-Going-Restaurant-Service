package be.kdg.sa.restaurantservice.api.menu;

import be.kdg.sa.restaurantservice.api.dish.DishDto;
import be.kdg.sa.restaurantservice.domain.menu.Menu;
import org.jmolecules.ddd.annotation.ValueObject;

import java.util.List;

@ValueObject
public record MenuDto(String name, List<DishDto> dishes) {
//    public static MenuDto fromDomain(final Menu menu) {
//        return new MenuDto(
//                menu.getName(),
//                menu.getDishes()
//        );
//    }
}
