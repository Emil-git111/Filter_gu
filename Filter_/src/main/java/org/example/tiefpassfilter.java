package org.example;

public class tiefpassfilter extends Signal {

    private Signal eingangssignal;
    private double alpha;
    private double letzterWert = 0;

    public tiefpassfilter(Signal eingangssignal, double alpha) {
        super(0, 0);
        this.eingangssignal = eingangssignal;
        this.alpha = alpha;
    }


    public double getWert(double t) {
        double x = eingangssignal.getWert(t);

        letzterWert = alpha * x + (1 - alpha) * letzterWert;

        return letzterWert;
    }
}