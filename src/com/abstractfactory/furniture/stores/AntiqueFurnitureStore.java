package com.abstractfactory.furniture.stores;

import com.abstractfactory.furniture.combinations.*;
import com.abstractfactory.furniture.factory.AbstractFurnitureFactory;
import com.abstractfactory.furniture.factory.AntiqueFurnitureFactory;

public class AntiqueFurnitureStore extends FurnitureStore{
    @Override
    protected Furniture createFurniture(String type) {
        Furniture furniture = null;
        AbstractFurnitureFactory furnitureFactory = new AntiqueFurnitureFactory();

        if (type.equals("Seating")) {
            furniture = new SeatingFurniture(furnitureFactory);
        } else if (type.equals("Minimal")) {
            furniture = new MinimalFurniture(furnitureFactory);
        } else if (type.equals("Medium")) {
            furniture = new MediumFurniture(furnitureFactory);
        } else if (type.equals("All")) {
            furniture = new AllFurniture(furnitureFactory);
        }

        return furniture;
    }
}