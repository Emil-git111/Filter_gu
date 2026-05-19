package org.example;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartFrame;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;

public class Main {

    public static void main(String[] args) {

        DefaultCategoryDataset daten = new DefaultCategoryDataset();

        sinusfunktion sinus = new sinusfunktion(100, 0.04);
        dreiecksfunktion dreieck = new dreiecksfunktion(100, 0.004);
        rechteckfunktion rechteck = new rechteckfunktion(100, 0.01);

        tiefpassfilter gefiltertsinus = new tiefpassfilter(sinus, 0.1);
        tiefpassfilter Gefiltertdreick = new tiefpassfilter(dreieck, 0.01);
        tiefpassfilter Gefiltertrech = new tiefpassfilter(rechteck, 0.01);




        for (int i = 1; i <= 1000; i++) {

            daten.addValue(sinus.getWert(i), "Sinus", String.valueOf(i));
//            daten.addValue(dreieck.getWert(i), "Dreieck", String.valueOf(i));
//            daten.addValue(rechteck.getWert(i), "Rechteck", String.valueOf(i));

            daten.addValue(gefiltertsinus.getWert(i), "Gefiltertsin", String.valueOf(i));
//            daten.addValue(Gefiltertdreick.getWert(i), "Gefiltertdreick", String.valueOf(i));
//            daten.addValue(Gefiltertrech.getWert(i), "Gefiltertrech", String.valueOf(i));
        }

        JFreeChart diagramm = ChartFactory.createLineChart(
                "Signale",
                "Zeit",
                "Millivolt",
                daten
        );

        ChartFrame fenster = new ChartFrame("Mein Graph", diagramm);
        fenster.pack();
        fenster.setVisible(true);
    }
}