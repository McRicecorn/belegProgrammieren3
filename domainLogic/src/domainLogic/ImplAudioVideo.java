package domainLogic;

import contract.AudioVideo;
import contract.Tag;
import contract.Uploader;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;

public class ImplAudioVideo implements AudioVideo {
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
    //Audio
    private int samplingRate;


    public ImplAudioVideo(String address, Collection<Tag> tags, int accessCount, long size, Uploader uploader, BigDecimal cost, int resolution, int samplingRate) {
        this.Address = address;
        this.Tags = new ArrayList<>(tags);
        this.AccessCount = accessCount;
        this.Size = size;
        this.Uploader = uploader;
        this.uploadDate = Instant.now();
        this.Cost = cost;
        this.Resolution = resolution;
        this.samplingRate = samplingRate;
    }



    @Override
    public Collection<Tag> getTags() {
        return Tags;
    }

    @Override
    public String getAddress() {
        return Address;
    }

    @Override
    public int getAccessCount() {
        return AccessCount;
    }


    public void incrementAccessCount(){
        this.AccessCount++;
    }

    @Override
    public long getSize() {
        return Size;
    }

    @Override
    public Uploader getUploader() {
        return Uploader;
    }

    @Override
    public Duration getAvailability() {
        return Duration.between(uploadDate, Instant.now());
    }


    @Override
    public BigDecimal getCost() {
        return Cost;
    }

    @Override
    public int getResolution() {
        return Resolution;
    }

    @Override
    public int getSamplingRate() {
        return samplingRate;
    }


}
