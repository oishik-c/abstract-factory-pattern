package com.abstractfactory.furniture.parts.table;

public class ArtDecoTable implements Table{
    @Override
    public void hasLegs() {
        System.out.println("The Art Deco Table does NOT have legs");
    }

    @Override
    public void looksSimple() {
        System.out.println("The Art Deco Table looks complex");
    }
}
