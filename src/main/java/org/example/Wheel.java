package org.example;

import org.springframework.stereotype.Component;

@Component
public class Wheel {
    static public void rotate() {
        System.out.println("Wheel is rotating");
    }
}
