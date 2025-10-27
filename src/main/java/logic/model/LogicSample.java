package logic.model;

import java.util.List;

public class LogicSample {
    private final int sampleNumber;
    private final List<Integer> channels;

    public LogicSample(int sampleNumber, List<Integer> channels) {
        this.sampleNumber = sampleNumber;
        this.channels = channels;
    }

    public int getSampleNumber() {
        return sampleNumber;
    }

    public List<Integer> getChannels() {
        return channels;
    }

    public int getChannelValue(int index) {
        return channels.get(index);
    }
}
