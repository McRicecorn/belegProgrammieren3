package event;

import contract.Tag;
import contract.Uploader;

import java.math.BigDecimal;
import java.util.Collection;

public class InsertAudioEvent implements Event {
    public Collection<Tag> getTags() {
        return tags;
    }

    public long getSize() {
        return size;
    }

    public Uploader getUploader() {
        return uploader;
    }

    public BigDecimal getCost() {
        return cost;
    }

    public int getSamplingRate() {
        return samplingRate;
    }

    public final Collection<Tag> tags;
    public final long size;
    public final Uploader uploader;
    public final BigDecimal cost;
    public final int samplingRate;

    public InsertAudioEvent(Collection<Tag> tags, long size,
                            Uploader uploader,
                            BigDecimal cost,
                            int samplingRate) {
        this.tags = tags;
        this.size = size;
        this.uploader = uploader;
        this.cost = cost;
        this.samplingRate = samplingRate;
    }
}

