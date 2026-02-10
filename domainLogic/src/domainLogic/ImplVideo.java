package domainLogic;

import contract.Tag;
import contract.Uploader;
import contract.Video;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;

public class ImplVideo implements Video {
    //MediaContent
    private String Address;
    private Collection<Tag> Tags;
    private int AccessCount;
    private long Size;
    //Uploadable
    private Uploader Uploader;
    //private Duration Availability;
    private final Instant uploadDate;

    private BigDecimal Cost;
    //Video
    private int Resolution;

    public void setAddress(String address) {
        this.Address = address;
    }

    public ImplVideo(String address, Collection<Tag> tags, int accessCount, long size, Uploader uploader, BigDecimal cost, int resolution) {
        this.Address = address;
        this.Tags = new ArrayList<>(tags);
        this.AccessCount = accessCount;
        this.Size = size;
        this.Uploader = uploader;
        this.uploadDate = Instant.now();
        this.Cost = cost;
        this.Resolution = resolution;
    }


    @Override
    public String getAddress() {
        return Address;
    }

    @Override
    public int getResolution() {
        return Resolution;
    }

    @Override
    public BigDecimal getCost() {
        return Cost;
    }

    @Override
    public Duration getAvailability() {
        return Duration.between(uploadDate, Instant.now());
    }

    @Override
    public Uploader getUploader() {
        return Uploader;
    }

    @Override
    public long getSize() {
        return Size;
    }

    @Override
    public int getAccessCount() {
        return AccessCount;
    }

    @Override
    public Collection<Tag> getTags() {
        return Tags;
    }


    public void incrementAccessCount(){
        this.AccessCount++;
    }

}
