package org.example;

public class rechteckfunktion extends Signal {

    public rechteckfunktion(double amplitude, double frequenz) {
        super(amplitude, frequenz);
    }


    public double getWert(double t) {
        double periode = 1.0 / frequenz;
        double zeit = t % periode;

        if (zeit < periode / 2) {
            return amplitude;
        } else {
            return 0;
        }
    }
}