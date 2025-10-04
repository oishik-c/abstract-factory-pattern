package com.abstractfactory.furniture.parts.chair;

public class ArtDecoChair extends Chair{
    public ArtDecoChair() {
        super("Art Deco");
    }

    @Override
    public boolean hasLegs() {
        return true;
    }
}
