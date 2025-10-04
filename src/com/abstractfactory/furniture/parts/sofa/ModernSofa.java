package com.abstractfactory.furniture.parts.sofa;

public class ModernSofa implements Sofa{
    @Override
    public void canSleep() {
        System.out.println("You CANNOT sleep on the Modern Sofa");
    }

    @Override
    public void hasLegs() {
        System.out.println("The Modern Sofa does NOT have legs");
    }
}
