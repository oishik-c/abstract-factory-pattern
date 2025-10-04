package com.abstractfactory.furniture.factory;

import com.abstractfactory.furniture.parts.chair.Chair;
import com.abstractfactory.furniture.parts.sofa.Sofa;
import com.abstractfactory.furniture.parts.table.Table;

public interface AbstractFurnitureFactory {
    Chair createChair();
    Sofa createSofa();
    Table createTable();
}
