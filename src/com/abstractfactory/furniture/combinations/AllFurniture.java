package com.abstractfactory.furniture.combinations;

import com.abstractfactory.furniture.factory.AbstractFurnitureFactory;

public class AllFurniture extends Furniture{
    private final AbstractFurnitureFactory abstractFurnitureFactory;

    public AllFurniture(AbstractFurnitureFactory abstractFurnitureFactory) {
        this.abstractFurnitureFactory = abstractFurnitureFactory;
    }

    @Override
    public void assemble() {
        System.out.println("Assembling All Furniture");
        chair = abstractFurnitureFactory.createChair();
        sofa = abstractFurnitureFactory.createSofa();
        table = abstractFurnitureFactory.createTable();
    }
}
