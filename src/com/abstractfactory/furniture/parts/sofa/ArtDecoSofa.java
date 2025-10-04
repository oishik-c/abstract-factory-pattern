package com.abstractfactory.furniture.parts.sofa;

public class ArtDecoSofa implements Sofa{
    @Override
    public void hasLegs() {
        System.out.println("The Art Deco Sofa has legs");
    }

    @Override
    public void canSleep() {
        System.out.println("You can sleep on the Art Deco Sofa");
    }
}
