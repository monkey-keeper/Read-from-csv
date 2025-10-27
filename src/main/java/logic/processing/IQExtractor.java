package logic.processing;

import logic.model.LogicSample;
import org.jfree.data.xy.XYSeries;

import java.util.*;

public class IQExtractor {
    private static final int CLOCK_CHANNEL = 15;
    private static final int INVERSE_CLOCK_CHANNEL = 14;
    private static final int DATA_CHANNELS = 12;

    /**
     * Извлекает данные для I и Q сигналов по каналу dataChannel.
     */
    public static ExtractedIQ extract(List<LogicSample> samples) {
        Map<Integer, XYSeries> iChannels = new LinkedHashMap<>();
        Map<Integer, XYSeries> qChannels = new LinkedHashMap<>();

        for (int ch = 0; ch < DATA_CHANNELS; ch++) {
            iChannels.put(ch, new XYSeries("I_Channel_" + ch));
            qChannels.put(ch, new XYSeries("Q_Channel_" + ch));
        }

        XYSeries iTotal = new XYSeries("I_total");
        XYSeries qTotal = new XYSeries("Q_total");
        XYSeries reconstructed = new XYSeries("Reconstructed_Analog");

        for (LogicSample s : samples) {
            int sample = s.getSampleNumber();
            int clk = s.getChannelValue(CLOCK_CHANNEL);
            int invClk = s.getChannelValue(INVERSE_CLOCK_CHANNEL);

            if (clk == invClk) {
                System.err.println("Warning: channel_14 not inverse at sample " + sample);
            }

            int totalValue = 0;
            for (int ch = 0; ch < DATA_CHANNELS; ch++) {
                int bit = s.getChannelValue(ch);
                totalValue = (totalValue << 1) | bit;

                if (clk == 1) {
                    iChannels.get(ch).add(sample, bit);
                } else {
                    qChannels.get(ch).add(sample, bit);
                }
            }

            if (clk == 1) {
                iTotal.add(sample, totalValue);
            } else {
                qTotal.add(sample, totalValue);
            }

            if (iTotal.getItemCount() > 0 && qTotal.getItemCount() > 0) {
                double iVal = iTotal.getY(iTotal.getItemCount() - 1).doubleValue();
                double qVal = qTotal.getY(qTotal.getItemCount() - 1).doubleValue();
                double amplitude = Math.sqrt(iVal * iVal + qVal * qVal);
                reconstructed.add(sample, amplitude);
            }
        }

        return new ExtractedIQ(iChannels, qChannels, iTotal, qTotal, reconstructed);
    }

    public static class ExtractedIQ {
        private final Map<Integer, XYSeries> iChannels;
        private final Map<Integer, XYSeries> qChannels;
        private final XYSeries iTotal;
        private final XYSeries qTotal;
        private final XYSeries reconstructed;

        public ExtractedIQ(Map<Integer, XYSeries> iChannels,
                           Map<Integer, XYSeries> qChannels,
                           XYSeries iTotal, XYSeries qTotal,
                           XYSeries reconstructed) {
            this.iChannels = iChannels;
            this.qChannels = qChannels;
            this.iTotal = iTotal;
            this.qTotal = qTotal;
            this.reconstructed = reconstructed;
        }

        public Map<Integer, XYSeries> getIChannels() { return iChannels; }
        public Map<Integer, XYSeries> getQChannels() { return qChannels; }
        public XYSeries getITotal() { return iTotal; }
        public XYSeries getQTotal() { return qTotal; }
        public XYSeries getReconstructed() { return reconstructed; }
    }
}
