package logic.visualization;

import logic.processing.IQExtractor.ExtractedIQ;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.xy.XYSeriesCollection;

import javax.swing.*;
import java.awt.*;

public class LogicChart extends JFrame {

    public LogicChart(ExtractedIQ data) {
        setTitle("Logic Analyzer - I/Q Visualization");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 1200);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(8, 2, 5, 5)); // 16 графиков

        // 12 отдельных каналов
        for (int ch = 0; ch < 12; ch++) {
            XYSeriesCollection dsI = new XYSeriesCollection(data.getIChannels().get(ch));
            XYSeriesCollection dsQ = new XYSeriesCollection(data.getQChannels().get(ch));

            JFreeChart chartI = ChartFactory.createXYLineChart(
                    "I_Channel_" + ch, "Sample", "Value",
                    dsI, PlotOrientation.VERTICAL, false, false, false);

            JFreeChart chartQ = ChartFactory.createXYLineChart(
                    "Q_Channel_" + ch, "Sample", "Value",
                    dsQ, PlotOrientation.VERTICAL, false, false, false);

            panel.add(new ChartPanel(chartI));
            panel.add(new ChartPanel(chartQ));
        }

        // 2 total-графика
        XYSeriesCollection dsITotal = new XYSeriesCollection(data.getITotal());
        XYSeriesCollection dsQTotal = new XYSeriesCollection(data.getQTotal());

        JFreeChart chartITotal = ChartFactory.createXYLineChart(
                "I_total", "Sample", "Amplitude",
                dsITotal, PlotOrientation.VERTICAL, false, false, false);

        JFreeChart chartQTotal = ChartFactory.createXYLineChart(
                "Q_total", "Sample", "Amplitude",
                dsQTotal, PlotOrientation.VERTICAL, false, false, false);

        XYSeriesCollection dsReconstructed = new XYSeriesCollection(data.getReconstructed());
        JFreeChart chartReconstructed = ChartFactory.createXYLineChart(
                "Reconstructed_Analog", "Sample", "Amplitude",
                dsReconstructed, PlotOrientation.VERTICAL, false, false, false);

        panel.add(new ChartPanel(chartITotal));
        panel.add(new ChartPanel(chartQTotal));
        panel.add(new ChartPanel(chartReconstructed));

        JScrollPane scroll = new JScrollPane(panel);
        setContentPane(scroll);
    }
}
