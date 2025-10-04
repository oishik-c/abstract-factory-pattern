package com.abstractfactory.furniture.combinations;

import com.abstractfactory.furniture.factory.AbstractFurnitureFactory;

public class MediumFurniture extends Furniture{
    private final AbstractFurnitureFactory abstractFurnitureFactory;

    public MediumFurniture(AbstractFurnitureFactory abstractFurnitureFactory) {
        this.abstractFurnitureFactory = abstractFurnitureFactory;
    }

    @Override
    public void assemble() {
        System.out.println("Assembling Medium Furniture...");
        chair = null;
        sofa = abstractFurnitureFactory.createSofa();
        table = abstractFurnitureFactory.createTable();
    }
}
