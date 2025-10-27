package logic.io;

import logic.model.LogicSample;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class LogicDataLoader {
    private String sampleRate;
    private String samplesCount;

    public static class LogicData {
        private final String sampleRate;
        private final String samplesCount;
        private final List<LogicSample> samples;

        public LogicData(String sampleRate, String samplesCount, List<LogicSample> samples) {
            this.sampleRate = sampleRate;
            this.samplesCount = samplesCount;
            this.samples = samples;
        }

        public String getSampleRate() { return sampleRate; }
        public String getSamplesCount() { return samplesCount; }
        public List<LogicSample> getSamples() { return samples; }
    }

    public LogicData loadFromCsv(String path) throws IOException {
        List<String> lines = Files.readAllLines(Paths.get(path));
        if (lines.size() < 4) throw new IOException("Недостаточно строк в файле");

        String[] row1 = lines.get(0).split(",");
        String[] row2 = lines.get(1).split(",");
        String[] header = lines.get(2).split(",");

        this.sampleRate = row2[0].replace("\"", "").trim();
        this.samplesCount = row2[1].replace("\"", "").trim();

        List<LogicSample> data = new ArrayList<>();

        for (int i = 3; i < lines.size(); i++) { // пропускаем первые две строки
            String line = lines.get(i).trim();
            if (line.isEmpty()) continue;

            String[] cols = line.split(",", -1);
            if (cols.length < 2) continue;

            try {
                int sampleNumber = Integer.parseInt(cols[0].replace("\"", "").trim());
                List<Integer> channels = new ArrayList<>();

                for (int j = 1; j <= 16 && j < cols.length; j++) {
                    String val = cols[j].replace("\"", "").trim();
                    if (!cols[j].isEmpty())
                        channels.add(Integer.parseInt(val));
                    else channels.add(0);
                }

                data.add(new LogicSample(sampleNumber, channels));

            } catch (NumberFormatException ignored) {
            }
        }
        return new LogicData(sampleRate, samplesCount, data);
    }
}
