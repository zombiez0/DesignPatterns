package org.designpatterns.strategy;

public class StrategyPatternMain {

    public static void main(String[] args) {
        Vehicle offRoadVehicle = new OffRoadVehicle();
        offRoadVehicle.drive();

        Vehicle monsterTruckVehicle = new MonsterTruckRoadVehicle();
        monsterTruckVehicle.drive();

        Vehicle normalRoadVehicle = new NormalRoadVehicle();
        normalRoadVehicle.drive();
    }
}
