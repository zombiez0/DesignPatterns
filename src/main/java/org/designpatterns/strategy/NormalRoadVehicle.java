package org.designpatterns.strategy;

import org.designpatterns.strategy.strategies.NormalDriveStrategyPatten;

public class NormalRoadVehicle extends Vehicle{

    NormalRoadVehicle() {
        super(new NormalDriveStrategyPatten());
    }

    public void drive() {
        super.drive();
    }

}
