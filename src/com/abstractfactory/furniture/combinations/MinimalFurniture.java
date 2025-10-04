package com.abstractfactory.furniture.combinations;

import com.abstractfactory.furniture.factory.AbstractFurnitureFactory;

public class MinimalFurniture extends Furniture{
    private final AbstractFurnitureFactory abstractFurnitureFactory;

    public MinimalFurniture(AbstractFurnitureFactory abstractFurnitureFactory) {
        this.abstractFurnitureFactory = abstractFurnitureFactory;
    }

    @Override
    public void assemble() {
        System.out.println("Assembling Minimal Furniture...");
        chair = abstractFurnitureFactory.createChair();
        sofa = null;
        table = abstractFurnitureFactory.createTable();
    }
}
