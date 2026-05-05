package org.example;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartFrame;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;

public class Main {

    public static void main(String[] args) {

        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        for (int i = 1; i <= 1000; i++) {

            double rechteck = rechteckFunktion(i);
            double sinus = sinusFunktion(i);

            dataset.addValue(rechteck, "Rechteck", String.valueOf(i));
            dataset.addValue(sinus, "Sinus", String.valueOf(i));
        }

        // Chart erstellen
        JFreeChart chart = ChartFactory.createLineChart(
                "Signale",
                "Zeit",
                "miliVolt",
                dataset
        );

        ChartFrame frame = new ChartFrame("Mein Graph", chart);
        frame.pack();
        frame.setVisible(true);
    }

    public static double rechteckFunktion(int i) {
        int block = i / 100;
        return (block % 2 == 1) ? 100 : 0;
    }

    public static double sinusFunktion(int i) {
        double amplitude = 100;
        double frequenz = 0.01;
        return amplitude * Math.sin(frequenz * i);
    }
}