package com.abstractfactory.furniture.parts.chair;

public class AntiqueChair extends Chair{
    public AntiqueChair() {
        super("Antique");
    }

    @Override
    public boolean hasLegs() {
        return true;
    }
}
