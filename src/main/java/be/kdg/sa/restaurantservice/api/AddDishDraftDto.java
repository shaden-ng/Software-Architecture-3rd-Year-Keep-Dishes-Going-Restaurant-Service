package be.kdg.sa.restaurantservice.api;

import be.kdg.sa.restaurantservice.domain.dish.Category;
import be.kdg.sa.restaurantservice.domain.dish.Tag;

public class AddDishDraftDto {
    public String name;
    public String description;
    public double price;
    public Integer preparationTime;
    public Category category;
    public Tag tag;
}
