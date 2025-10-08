package org.designpatterns.strategy.strategies;

public class NormalDriveStrategyPatten implements IStrategyPattern {

    @Override
    public void drive() {
        System.out.println("Drive of NormalDriveStrategyPatten");
    }
}
