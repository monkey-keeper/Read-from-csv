package logic.io;

import logic.model.LogicSample;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class LogicDataLoader {
    public List<LogicSample> loadFromCsv(String path) throws IOException {
        List<String> lines = Files.readAllLines(Paths.get(path));
        List<LogicSample> samples = new ArrayList<>();

        for (int i = 2; i < lines.size(); i++) { // пропускаем первые две строки
            String line = lines.get(i).trim();
            if (line.isEmpty()) continue;

            String[] cols = line.split(",");
            if (cols.length < 17) continue;

            try {
                int sampleNumber = Integer.parseInt(cols[0]);
                List<Integer> channels = new ArrayList<>();

                for (int j = 1; j <= 16; j++) {
                    channels.add(Integer.parseInt(cols[j]));
                }

                samples.add(new LogicSample(sampleNumber, channels));

            } catch (NumberFormatException ignored) {
            }
        }
        return samples;
    }
}
