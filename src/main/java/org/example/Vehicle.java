package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Vehicle {
    @Autowired
    private Wheel wheel;

    @Autowired
    private Engine engine;

    public void drive() {
//        Engine engine = new Engine();
//        Wheel wheel = new Wheel();

        engine.startEngine();
        wheel.rotate();
        System.out.println("Vehicle has started driving");
    }
}
