package com.abstractfactory.furniture.parts.table;

public class AntiqueTable implements Table{
    @Override
    public void hasLegs() {
        System.out.println("The Antique Table has legs");
    }

    @Override
    public void looksSimple() {
        System.out.println("The Antique Table looks pretty simple, but old");
    }
}
