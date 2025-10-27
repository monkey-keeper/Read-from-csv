package logic;

import logic.io.LogicDataLoader;
import logic.model.LogicSample;
import logic.processing.IQExtractor;
import logic.visualization.LogicChart;

import javax.swing.*;
import java.io.IOException;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        if (args.length < 1) {
            System.err.println("Usage: java -jar LogicAnalyzer.jar <path_to_csv>");
            System.exit(1);
        }

        String path = args[0];
        LogicDataLoader loader = new LogicDataLoader();
        LogicDataLoader.LogicData data = loader.loadFromCsv(path);

        System.out.println("Sample Rate: " + data.getSampleRate());
        System.out.println("Samples Count: " + data.getSamplesCount());
        System.out.println("Parsed " + data.getSamples().size() + " rows");

        IQExtractor.ExtractedIQ iq = IQExtractor.extract(data.getSamples());

        SwingUtilities.invokeLater(() -> {
            LogicChart chart = new LogicChart(iq);
            chart.setVisible(true);
        });
    }
}