package com.abstractfactory.furniture.stores;

import com.abstractfactory.furniture.combinations.Furniture;

public abstract class FurnitureStore {
    public void viewFurniture(String type){
        Furniture furniture;

        furniture = createFurniture(type);

        furniture.assemble();
        furniture.describe();
    }

    protected abstract Furniture createFurniture(String type);
}
