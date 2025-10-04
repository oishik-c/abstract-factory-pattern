package com.abstractfactory.furniture.factory;

import com.abstractfactory.furniture.parts.chair.Chair;
import com.abstractfactory.furniture.parts.chair.ModernChair;
import com.abstractfactory.furniture.parts.sofa.ModernSofa;
import com.abstractfactory.furniture.parts.sofa.Sofa;
import com.abstractfactory.furniture.parts.table.ModernTable;
import com.abstractfactory.furniture.parts.table.Table;

public class ModernFurnitureFactory implements AbstractFurnitureFactory{
    @Override
    public Chair createChair() {
        return new ModernChair();
    }

    @Override
    public Sofa createSofa() {
        return new ModernSofa();
    }

    @Override
    public Table createTable() {
        return new ModernTable();
    }
}
