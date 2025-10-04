package com.abstractfactory.furniture.parts.chair;

public class ModernChair extends Chair{
    public ModernChair() {
        super("Modern");
    }

    public boolean hasLegs() {
        return false;
    }
}
