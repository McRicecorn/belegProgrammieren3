package domainLogic;

import contract.Tag;
import contract.Uploader;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.Instant;
import java.util.*;


// Entscheiden, wann accessCount erhöht werden soll
public class Manager {

    private final long gesamtKapazitaet = 10_000L;
    private long belegeteKapazitaet = 0L;
    private long nextAddressId = 1L;

    ArrayList<ImplUploader> producers = new ArrayList<>();
    ArrayList<ImplAudio> audios = new ArrayList<>();
    ArrayList<ImplVideo> videos = new ArrayList<>();
    ArrayList<ImplAudioVideo> audiosVideos = new ArrayList<>();


    //CRUD - CREATE
    public boolean createProducer(String name){
        if(name == null) return false;
        for(ImplUploader uploader : producers){
            if ( uploader.getName().equals(name)){
                return false;
            }
        }

        ImplUploader uploader = new ImplUploader(name);
        producers.add(uploader);
        return true;

    }

    public boolean einfuegenAudio(Collection<Tag> tags, Long size,Uploader uploader, BigDecimal cost, int samplingRate){

        ImplAudio audio = createAudio(tags, size, uploader, cost, samplingRate);
        if (audio == null) return false;
        if (!producers.contains(audio.getUploader())){
            return false;
        }
        audios.add(audio);


        return true;
    }

    public boolean einfuegenVideo(Collection<Tag> tags, Long size,Uploader uploader, BigDecimal cost, int resolution){
        ImplVideo video = createVideo(tags, size, uploader, cost, resolution);
        if (video == null) return false;
        if (!producers.contains(video.getUploader())){
            return false;
        }
        videos.add(video);


        return true;
    }

    public boolean einfuegenAudioVideo(Collection<Tag> tags, Long size,Uploader uploader, BigDecimal cost, int resolution, int samplingRate){
        ImplAudioVideo audioVideo = createAudioVideo(tags, size, uploader, cost, resolution,samplingRate);
        if (audioVideo == null) return false;
        if (!producers.contains(audioVideo.getUploader())){
            return false;
        }
        audiosVideos.add(audioVideo);


        return true;
    }




    public ImplAudio createAudio(
            Collection<Tag> tags,
            long size,
            Uploader uploader,
            BigDecimal cost,
            int samplingRate
    ) {
        if (tags == null  || uploader == null || cost == null ) return null;
        if (size <= 0) return null;

        if (belegeteKapazitaet + size > gesamtKapazitaet) return null;

        String address = "media-" + nextAddressId++;

        ImplAudio audio = new ImplAudio(
                address,
                tags,
                0,
                size,
                uploader,
                cost,
                samplingRate
        );

        belegeteKapazitaet += size;
        return audio;
    }

    public ImplVideo createVideo(
            Collection<Tag> tags,
            long size,
            Uploader uploader,
            BigDecimal cost,
            int resolution
    ) {
        if (tags == null  || uploader == null || cost == null ) return null;
        if (size <= 0) return null;

        if (belegeteKapazitaet + size > gesamtKapazitaet) return null;

        String address = "media-" + nextAddressId++;

        ImplVideo video = new ImplVideo(
                address,
                tags,
                0,
                size,
                uploader,
                cost,
                resolution
        );

        belegeteKapazitaet += size;
        return video;
    }

    public ImplAudioVideo createAudioVideo( Collection<Tag> tags, long size,Uploader uploader, BigDecimal cost, int samplingRate, int resolution){
        if (tags == null  || uploader == null || cost == null ) return null;
        if (size <= 0) return null;

        if (belegeteKapazitaet + size > gesamtKapazitaet) return null;

        String address = "media-" + nextAddressId++;

        ImplAudioVideo  audioVideo = new ImplAudioVideo(
                address,
                tags,
                0,
                size,
                uploader,
                cost,
                resolution,
                samplingRate
        );

        belegeteKapazitaet += size;
        return audioVideo;
    }
    //CRUD - READ

    public List<ImplAudio> getAudios() {
        return List.copyOf(audios);
    }

    public List<ImplVideo> getVideos(){
        return List.copyOf(videos);
    }

    public List<ImplAudioVideo> getAudiosVideos(){
        return List.copyOf(audiosVideos);
    }

    public long getGesamtKapazitaet(){
        return gesamtKapazitaet;
    }
    public long getBelegeteKapazitaet(){
        return  belegeteKapazitaet;
    }

    public Map<String, Integer> getProducersMediaCount() {
        Map<String, Integer> producerMediaCount = new HashMap<>();

        for (ImplUploader uploader : producers) {
            int count = 0;

            for (ImplAudio audio : audios) {
                if (audio.getUploader().equals(uploader)) count++;
            }
            for (ImplVideo video : videos) {
                if (video.getUploader().equals(uploader)) count++;
            }
            for (ImplAudioVideo av : audiosVideos) {
                if (av.getUploader().equals(uploader)) count++;
            }
            producerMediaCount.put(uploader.getName(), count);
        }

        return producerMediaCount;
    }

    //Abruf aller Vergebenen und nicht vergebenen Tags
    public Set<Tag> getUsedTags() {
        Set<Tag> used = EnumSet.noneOf(Tag.class);

        for (ImplAudio a : audios) {
            used.addAll(a.getTags());
        }
        for (ImplVideo v : videos) {
            used.addAll(v.getTags());
        }
        for (ImplAudioVideo av : audiosVideos) {
            used.addAll(av.getTags());
        }

        return used;
    }

    public Set<Tag> getUnusedTags() {
        Set<Tag> unused = EnumSet.allOf(Tag.class);
        unused.removeAll(getUsedTags());
        return unused;
    }


    //CRUD - Update
    //ändern, sodass nur 1 Methode alle übernimmt
    public boolean aendernAccessCount(String address) {
        if (address == null) return false;

        for (ImplAudio a : audios) {
            if (a.getAddress().equals(address)) {
                a.incrementAccessCount();
                return true;
            }
        }
        for (ImplVideo v : videos) {
            if (v.getAddress().equals(address)) {
                v.incrementAccessCount();
                return true;
            }
        }
        for (ImplAudioVideo av : audiosVideos) {
            if (av.getAddress().equals(address)) {
                av.incrementAccessCount();
                return true;
            }
        }
        return false;
    }





    //CRUD - Delete

    public boolean deleteProducer(String name){
        if(name == null) return false;
        for(ImplUploader uploader : producers){
            if(uploader.getName().equals(name)){
                producers.remove(uploader);
                return true;
            }

        }

        return false;
    }

    public boolean deleteAudio(String address){
        if (address == null) return false;
        for (ImplAudio audio : audios) {
            if (audio.getAddress().equals(address)) {
                audios.remove(audio);
                belegeteKapazitaet -= audio.getSize();
                return true;
            }
        }


        return false;
    }

    public boolean deleteVideo(String address){
        if (address == null) return false;
        for (ImplVideo video : videos) {
            if (video.getAddress().equals(address)) {
                videos.remove(video);
                belegeteKapazitaet -= video.getSize();

                return true;
            }
        }


        return false;
    }

    public boolean deleteAudioVideo(String address){

        if (address == null) return false;
        for (ImplAudioVideo audioVideo : audiosVideos) {
            if (audioVideo.getAddress().equals(address)) {
                audiosVideos.remove(audioVideo);
                belegeteKapazitaet -= audioVideo.getSize();
                return true;
            }
        }


        return false;    }

}
