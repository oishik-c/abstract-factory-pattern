package com.abstractfactory.furniture.main;

import com.abstractfactory.furniture.stores.*;

public class TestFurniture {
    public static void main(String[] args) {
        FurnitureStore furnitureStore = new AntiqueFurnitureStore();

        furnitureStore.viewFurniture("Seating");
    }
}
