package org.example;

public class sinusfunktion extends Signal {

    public sinusfunktion(double amplitude, double frequenz) {
        super(amplitude, frequenz);
    }

    public double getWert(double t) {
        return amplitude * Math.sin(2 * Math.PI * frequenz * t);
    }
}