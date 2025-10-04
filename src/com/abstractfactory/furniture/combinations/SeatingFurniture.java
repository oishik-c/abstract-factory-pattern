package com.abstractfactory.furniture.combinations;

import com.abstractfactory.furniture.factory.AbstractFurnitureFactory;

public class SeatingFurniture extends Furniture{
    private final AbstractFurnitureFactory abstractFurnitureFactory;

    public SeatingFurniture(AbstractFurnitureFactory abstractFurnitureFactory) {
        this.abstractFurnitureFactory = abstractFurnitureFactory;
    }

    @Override
    public void assemble() {
        System.out.println("Assembling Seating Furniture...");
        chair = abstractFurnitureFactory.createChair();
        sofa = abstractFurnitureFactory.createSofa();
        table = null;
    }
}
