package org.designpatterns.strategy;

import org.designpatterns.strategy.strategies.IStrategyPattern;

public class Vehicle {

    IStrategyPattern driveStrategy;
    public Vehicle(IStrategyPattern driveStrategy) {
        this.driveStrategy = driveStrategy;
    }

    public void drive() {
        this.driveStrategy.drive();
    }

}
