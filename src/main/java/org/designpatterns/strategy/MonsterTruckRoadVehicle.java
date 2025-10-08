package org.designpatterns.strategy;

import org.designpatterns.strategy.strategies.OffRoadStrategyPattern;

public class MonsterTruckRoadVehicle extends Vehicle{

    MonsterTruckRoadVehicle() {
        super(new OffRoadStrategyPattern());
    }

    public void drive() {
        super.drive();
    }

}
