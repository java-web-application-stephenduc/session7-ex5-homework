package com.re.ex5.model;

import java.util.List;

public class Combo {
    private String comboName;
    private List<String> itemList;
    private String bannerPath;


    public Combo(String comboName, List<String> itemList, String bannerPath) {
        this.comboName = comboName;
        this.itemList = itemList;
        this.bannerPath = bannerPath;
    }


    public Combo() {
    }

    public String getBannerPath() {
        return bannerPath;
    }

    public void setBannerPath(String bannerPath) {
        this.bannerPath = bannerPath;
    }

    public String getComboName() {
        return comboName;
    }

    public void setComboName(String comboName) {
        this.comboName = comboName;
    }

    public List<String> getItemList() {
        return itemList;
    }

    public void setItemList(List<String> itemList) {
        this.itemList = itemList;
    }
}


