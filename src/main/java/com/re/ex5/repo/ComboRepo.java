package com.re.ex5.repo;

import com.re.ex5.model.Combo;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Repository
public class ComboRepo {

    private static final List<Combo> comboList = new CopyOnWriteArrayList<>();

    public static void add(Combo combo) {
        comboList.add(combo);
    }

    public static List<Combo> getAll() {
        return comboList;
    }

}
