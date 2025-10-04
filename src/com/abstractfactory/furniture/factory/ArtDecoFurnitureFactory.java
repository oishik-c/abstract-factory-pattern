package com.abstractfactory.furniture.factory;

import com.abstractfactory.furniture.parts.chair.ArtDecoChair;
import com.abstractfactory.furniture.parts.chair.Chair;
import com.abstractfactory.furniture.parts.sofa.ArtDecoSofa;
import com.abstractfactory.furniture.parts.sofa.Sofa;
import com.abstractfactory.furniture.parts.table.ArtDecoTable;
import com.abstractfactory.furniture.parts.table.Table;

public class ArtDecoFurnitureFactory implements AbstractFurnitureFactory{
    @Override
    public Chair createChair() {
        return new ArtDecoChair();
    }

    @Override
    public Sofa createSofa() {
        return new ArtDecoSofa();
    }

    @Override
    public Table createTable() {
        return new ArtDecoTable();
    }
}
