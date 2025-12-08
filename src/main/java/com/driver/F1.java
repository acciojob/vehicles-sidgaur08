package com.driver;

public class F1 extends Car {

    public F1(String name, boolean isManual) {
        // Use arbitrary values for wheels, doors, gears, type, seats
        super(name, 4, 0, 6, isManual, "F1", 1);
    }

    public void accelerate(int rate){
        int newSpeed = getCurrentSpeed() + rate; // setting new speed

        if(newSpeed < 0) {
            newSpeed = 0;
        }

        if(newSpeed == 0) {
            stop();
            changeGear(1);
        } else if(newSpeed <= 50) {
            changeGear(1);
        } else if(newSpeed <= 100) {
            changeGear(2);
        } else if(newSpeed <= 150) {
            changeGear(3);
        } else if(newSpeed <= 200) {
            changeGear(4);
        } else if(newSpeed <= 250) {
            changeGear(5);
        } else {
            changeGear(6);
        }

        if(newSpeed > 0) {
            changeSpeed(newSpeed, getCurrentDirection());
        }
    }
}
