package org.example;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartFrame;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;

public class Main {

    public static void main(String[] args) {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        float wert = 0;

        for (int i = 1; i <= 1000; i++) {

            int block = i/100;

            if (block % 2 == 1) {
                wert = 100;
            } else {
                wert = 0;
            }

            dataset.addValue(wert, "Park", String.valueOf(i));
        }

        JFreeChart chart = ChartFactory.createLineChart(
                "Rechteck",
                "Zeit",
                "miliVolt",
                dataset
        );

        ChartFrame frame = new ChartFrame("Mein Graph", chart);
        frame.pack();
        frame.setVisible(true);
    }
}