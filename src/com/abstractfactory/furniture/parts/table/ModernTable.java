package com.abstractfactory.furniture.parts.table;

public class ModernTable implements Table{
    @Override
    public void hasLegs() {
        System.out.println("The Modern Table HAS tiny legs");
    }

    @Override
    public void looksSimple() {
        System.out.println("The Modern Table looks very simple");
    }
}
