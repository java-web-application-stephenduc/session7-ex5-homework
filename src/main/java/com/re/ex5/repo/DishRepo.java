package com.re.ex5.repo;

import com.re.ex5.model.Dish;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Repository
public class DishRepo {
    private static final List<Dish> dishList = new CopyOnWriteArrayList<>();

    static {
        dishList.add(new Dish("Phở Bò", "Món chính"));
        dishList.add(new Dish("Trà Sữa", "Đồ uống"));
    }

    public static void add(Dish dish) {
        dishList.add(dish);
    }

    public static List<Dish> getAll() {
        return dishList;
    }
}
