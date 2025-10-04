package com.abstractfactory.furniture.factory;

import com.abstractfactory.furniture.parts.chair.AntiqueChair;
import com.abstractfactory.furniture.parts.chair.Chair;
import com.abstractfactory.furniture.parts.sofa.AntiqueSofa;
import com.abstractfactory.furniture.parts.sofa.Sofa;
import com.abstractfactory.furniture.parts.table.AntiqueTable;
import com.abstractfactory.furniture.parts.table.Table;

public class AntiqueFurnitureFactory implements AbstractFurnitureFactory{
    @Override
    public Chair createChair() {
        return new AntiqueChair();
    }

    @Override
    public Sofa createSofa() {
        return new AntiqueSofa();
    }

    @Override
    public Table createTable() {
        return new AntiqueTable();
    }
}
