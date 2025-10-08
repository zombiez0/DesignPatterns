package org.designpatterns.strategy;

import org.designpatterns.strategy.strategies.OffRoadStrategyPattern;

public class OffRoadVehicle extends Vehicle{

    OffRoadVehicle() {
        super(new OffRoadStrategyPattern());
    }

    public void drive() {
        super.drive();
    }

}
