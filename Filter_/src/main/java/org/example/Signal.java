package org.example;

public abstract class Signal {
    protected double amplitude;
    protected double frequenz;

    public Signal(double amplitude, double frequenz) {
        this.amplitude = amplitude;
        this.frequenz = frequenz;
    }

    public abstract double getWert(double t);
}