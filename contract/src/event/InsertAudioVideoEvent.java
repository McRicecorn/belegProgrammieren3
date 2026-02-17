package event;

import contract.Tag;
import contract.Uploader;

import java.math.BigDecimal;
import java.util.Collection;

public class InsertAudioVideoEvent implements Event {


    public final Collection<Tag> tags;
    public final long size;
    public final Uploader uploader;
    public final BigDecimal cost;



    public final int  samplingRate;
    public final int resolution;

    public InsertAudioVideoEvent(Collection<Tag> tags, long size,
                            Uploader uploader,
                            BigDecimal cost,
                            int resolution,
                                 int samplingRate) {
        this.tags = tags;
        this.size = size;
        this.uploader = uploader;
        this.cost = cost;
        this.samplingRate = samplingRate;
        this.resolution = resolution;
    } public Collection<Tag> getTags() {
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

    public int getResolution() {
        return resolution;
    }
}

