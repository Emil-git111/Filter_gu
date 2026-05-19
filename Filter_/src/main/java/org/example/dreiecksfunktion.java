package org.example;

public class dreiecksfunktion extends Signal {

    public dreiecksfunktion(double amplitude, double frequenz) {
        super(amplitude, frequenz);
    }


    public double getWert(double t) {
        double T = 1.0 / frequenz;
        double time = t % T;

        if (time < T / 2) {
            return (4 * amplitude / T) * time - amplitude;
        } else {
            return -(4 * amplitude / T) * time + 3 * amplitude;
        }
    }
}