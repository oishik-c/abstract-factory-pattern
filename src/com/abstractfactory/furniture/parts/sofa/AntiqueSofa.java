package com.abstractfactory.furniture.parts.sofa;

public class AntiqueSofa implements Sofa{
    @Override
    public void hasLegs() {
        System.out.println("The Antique Sofa HAS legs");
    }

    @Override
    public void canSleep() {
        System.out.println("You can sleep on the Antique Sofa, but not comfortable");
    }
}
