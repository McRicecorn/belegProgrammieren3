package event;

import contract.Tag;
import contract.Uploader;

import java.math.BigDecimal;
import java.util.Collection;

public class InsertVideoEvent implements Event {


    public final Collection<Tag> tags;
    public final long size;
    public final Uploader uploader;
    public final BigDecimal cost;

    public int getResolution() {
        return resolution;
    }

    public final int resolution;

    public InsertVideoEvent(Collection<Tag> tags, long size,
                            Uploader uploader,
                            BigDecimal cost,
                            int resolution) {
        this.tags = tags;
        this.size = size;
        this.uploader = uploader;
        this.cost = cost;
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


}

