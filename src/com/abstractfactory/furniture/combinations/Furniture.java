package com.abstractfactory.furniture.combinations;

import com.abstractfactory.furniture.parts.chair.Chair;
import com.abstractfactory.furniture.parts.sofa.Sofa;
import com.abstractfactory.furniture.parts.table.Table;

public abstract class Furniture {
    protected Chair chair;
    protected Table table;
    protected Sofa sofa;

    public void describe(){
        if (chair != null) {
            System.out.println("Describing chair....");
            if (chair.hasLegs()){
                System.out.println("Chair has legs");
            } else {
                System.out.println("Chair does not have legs");
            }
            chair.sitOn();
            chair.sitOn();
            chair.getUp();
        }

        if (sofa != null) {
            System.out.println("Describing Sofa...");
            sofa.hasLegs();
            sofa.canSleep();
        }

        if (table != null) {
            System.out.println("Describing Table");
            table.hasLegs();
            table.looksSimple();
        }
    }

    public abstract void assemble();
}
