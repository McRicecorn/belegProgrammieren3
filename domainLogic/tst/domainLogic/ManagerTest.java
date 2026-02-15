package domainLogic;

import contract.Tag;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.*;

import static contract.Tag.*;
import static org.junit.jupiter.api.Assertions.*;
class ManagerTest {


    //CRUD - CREATE - Paths
    //Create Producer
    @Test
    void createProducer_functional(){
        Manager manager = new Manager();
        boolean b = manager.createProducer("test");

        assertTrue(b);
    }

    @Test
    void createProducer_existing(){
        Manager manager = new Manager();
        manager.createProducer("test");

        boolean b = manager.createProducer("test");

        assertFalse(b);
    }

    @Test
    void createProducer_null(){
        Manager manager = new Manager();

        boolean b = manager.createProducer(null);

        assertFalse(b);

    }

    //Tests - createAudio
    @Test
    void createAudio_functional(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");

        ImplAudio audio = manager.createAudio(EnumSet.of(Music,Review),1200L,manager.producers.get(0),new BigDecimal("2.50"),44100);

        assertNotNull(audio);
    }
    @Test
    void createAudio_nullTags(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");

        ImplAudio audio = manager.createAudio(null,1200L,manager.producers.get(0),new BigDecimal("2.50"),44100);

        assertNull(audio);
    }
    @Test
    void createAudio_nullSize(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");

        ImplAudio audio = manager.createAudio(EnumSet.of(Music,Review),0L,manager.producers.get(0),new BigDecimal("2.50"),44100);

        assertNull(audio);
    }

    @Test
    void createAudio_nullUploader(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");

        ImplAudio audio = manager.createAudio(EnumSet.of(Music,Review),1200L,null,new BigDecimal("2.50"),44100);

        assertNull(audio);
    }
    @Test
    void createAudio_nullCost(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");

        ImplAudio audio = manager.createAudio(EnumSet.of(Music,Review),1200L,manager.producers.get(0),null,44100);

        assertNull(audio);
    }

    @Test
    void createAudio_overCapacity(){

        Manager manager = new Manager();
        manager.createProducer("Jessie");

        ImplAudio audio = manager.createAudio(EnumSet.of(Music,Review),10001L,manager.producers.get(0),null,44100);

        assertNull(audio);
    }


    //Tests - einfuegenAudio
    @Test
    void einfuegenAudio_functional() {
        Manager manager = new Manager();
        manager.createProducer("Jessie");
        Set<Tag> tags = EnumSet.of(Tag.Music, Tag.Review);

        

        boolean result = manager.einfuegenAudio( tags,
                1200L,
                manager.producers.get(0),
                new BigDecimal("2.50"),
                44100 );

        assertTrue (result);
    }


    @Test
    void einfuegenAudio_nullTags(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");


        boolean result = manager.einfuegenAudio( null,
                1200L,
                manager.producers.get(0),
                new BigDecimal("2.50"),
                44100 );

        assertFalse(result);

    }


    @Test
    void einfuegenAudio_nullSize(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");
        Set<Tag> tags = EnumSet.of(Tag.Music, Tag.Review);

        boolean result = manager.einfuegenAudio( tags,
                0L,
                manager.producers.get(0),
                new BigDecimal("2.50"),
                44100 );

        assertFalse(result);

    }




    @Test
    void einfuegenAudio_nullUploader(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");
        Set<Tag> tags = EnumSet.of(Tag.Music, Tag.Review);

        boolean result = manager.einfuegenAudio( tags,
                13L,
                null,
                new BigDecimal("2.50"),
                44100 );

        assertFalse(result);

    }

    @Test
    void einfuegenAudio_nullCost(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");
        Set<Tag> tags = EnumSet.of(Tag.Music, Tag.Review);

        boolean result = manager.einfuegenAudio( tags,
                0L,
                manager.producers.get(0),
                null,
                44100 );

        assertFalse(result);

    }

    //Test mit SamplingRate


    @Test
    void einfuegenAudio_NotExistingProducer(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");
        Set<Tag> tags = EnumSet.of(Tag.Music, Tag.Review);



        boolean result = manager.einfuegenAudio( tags,
                1200L,
                new ImplUploader("test"),
                new BigDecimal("2.50"),
                44100 );

        assertFalse(result);


    }

    //Tests einfuegenVideo

    @Test
    void einfuegenVideo_functional(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");
        Set<Tag> tags = EnumSet.of(Tag.Music, Tag.Review);

        boolean result = manager.einfuegenVideo( tags,
                13L,
                manager.producers.get(0),
                new BigDecimal("2.50"),
                44100 );




        assertTrue(result);

    }

    @Test
    void einfuegenVideo_nullTags(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");


        boolean result = manager.einfuegenVideo( null,
                1200L,
                manager.producers.get(0),
                new BigDecimal("2.50"),
                44100 );

        assertFalse(result);

    }


    @Test
    void einfuegenVideo_nullSize(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");
        Set<Tag> tags = EnumSet.of(Tag.Music, Tag.Review);

        boolean result = manager.einfuegenVideo( tags,
                0L,
                manager.producers.get(0),
                new BigDecimal("2.50"),
                44100 );

        assertFalse(result);

    }

    @Test
    void einfuegenVideo_nullUploader(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");
        Set<Tag> tags = EnumSet.of(Tag.Music, Tag.Review);

        boolean result = manager.einfuegenVideo( tags,
                13L,
                null,
                new BigDecimal("2.50"),
                44100 );

        assertFalse(result);

    }

    @Test
    void einfuegenVideo_nullCost(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");
        Set<Tag> tags = EnumSet.of(Tag.Music, Tag.Review);

        boolean result = manager.einfuegenVideo( tags,
                0L,
                manager.producers.get(0),
                null,
                44100 );

        assertFalse(result);

    }


    @Test
    void einfuegenVideo_NotExistingProducer(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");
        Set<Tag> tags = EnumSet.of(Tag.Music, Tag.Review);



        boolean result = manager.einfuegenVideo( tags,
                1200L,
                new ImplUploader("test"),
                new BigDecimal("2.50"),
                44100 );

        assertFalse(result);

    }


    //CreateAudioVideo
    @Test
    void createAudioVideo_functional(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");

        ImplAudioVideo audioVideo = manager.createAudioVideo(EnumSet.of(Music,Review),1200L,manager.producers.get(0),new BigDecimal("2.50"),44100, 44100);

        assertNotNull(audioVideo);
    }
    @Test
    void createAudioVideo_nullTags(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");

        ImplAudioVideo audioVideo = manager.createAudioVideo(null,1200L,manager.producers.get(0),new BigDecimal("2.50"),44100,44100);

        assertNull(audioVideo);
    }
    @Test
    void createAudioVideo_nullSize(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");

        ImplAudioVideo audioVideo = manager.createAudioVideo(EnumSet.of(Music,Review),0L,manager.producers.get(0),new BigDecimal("2.50"),44100,44100);

        assertNull(audioVideo);
    }

    @Test
    void createAudioVideo_nullUploader(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");

        ImplAudioVideo audioVideo= manager.createAudioVideo(EnumSet.of(Music,Review),1200L,null,new BigDecimal("2.50"),44100,44100);

        assertNull(audioVideo);
    }
    @Test
    void createAudioVideo_nullCost(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");

        ImplAudioVideo audioVideo = manager.createAudioVideo(EnumSet.of(Music,Review),1200L,manager.producers.get(0),null,44100,44100);

        assertNull(audioVideo);
    }

    @Test
    void createAudioVideo_overCapacity(){

        Manager manager = new Manager();
        manager.createProducer("Jessie");

        ImplAudioVideo audioVideo = manager.createAudioVideo(EnumSet.of(Music,Review),10001L,manager.producers.get(0),null,44100,44100);

        assertNull(audioVideo);
    }


    //einfuegenAudioVideo
    @Test
    void einfuegenAudioVideo_nullTags(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");


        boolean result = manager.einfuegenAudioVideo( null,
                1200L,
                manager.producers.get(0),
                new BigDecimal("2.50"),
                44100 ,
                44100);

        assertFalse(result);

    }


    @Test
    void einfuegenAudioVideo_nullSize(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");
        Set<Tag> tags = EnumSet.of(Tag.Music, Tag.Review);

        boolean result = manager.einfuegenAudioVideo( tags,
                0L,
                manager.producers.get(0),
                new BigDecimal("2.50"),
                44100,
                44100);

        assertFalse(result);

    }

    @Test
    void einfuegenAudioVideo_nullUploader(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");
        Set<Tag> tags = EnumSet.of(Tag.Music, Tag.Review);

        boolean result = manager.einfuegenAudioVideo( tags,
                13L,
                null,
                new BigDecimal("2.50"),
                44100,
                44100);

        assertFalse(result);

    }

    @Test
    void einfuegenAudioVideo_nullCost(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");
        Set<Tag> tags = EnumSet.of(Tag.Music, Tag.Review);

        boolean result = manager.einfuegenAudioVideo( tags,
                0L,
                manager.producers.get(0),
                null,
                44100,
                44100);

        assertFalse(result);

    }

    @Test
    void einfuegenAudioVideo_NotExistingProducer(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");
        Set<Tag> tags = EnumSet.of(Tag.Music, Tag.Review);



        boolean result = manager.einfuegenAudioVideo( tags,
                1200L,
                new ImplUploader("test"),
                new BigDecimal("2.50"),
                44100, 44100 );

        assertFalse(result);

    }

    //Tests - createVideo
    @Test
    void createVideo_functional(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");

        ImplVideo video= manager.createVideo(EnumSet.of(Music,Review),1200L,manager.producers.get(0),new BigDecimal("2.50"),44100);

        assertNotNull(video);
    }
    @Test
    void createVideo_nullTags(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");

        ImplVideo video = manager.createVideo(null,1200L,manager.producers.get(0),new BigDecimal("2.50"),44100);

        assertNull(video);
    }
    @Test
    void createVideo_nullSize(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");

        ImplVideo video = manager.createVideo(EnumSet.of(Music,Review),0L,manager.producers.get(0),new BigDecimal("2.50"),44100);

        assertNull(video);
    }

    @Test
    void createVideo_nullUploader(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");

        ImplVideo video = manager.createVideo(EnumSet.of(Music,Review),1200L,null,new BigDecimal("2.50"),44100);

        assertNull(video);
    }
    @Test
    void createVideo_nullCost(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");

        ImplVideo video = manager.createVideo(EnumSet.of(Music,Review),1200L,manager.producers.get(0),null,44100);

        assertNull(video);
    }

    @Test
    void createVideo_overCapacity(){

        Manager manager = new Manager();
        manager.createProducer("Jessie");

        ImplVideo video = manager.createVideo(EnumSet.of(Music,Review),10001L,manager.producers.get(0),null,44100);

        assertNull(video);
    }

    //CRUD - READ
    //Test getAudio/Video/AudioVideo
    @Test
    void getAudios(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");

        manager.einfuegenAudio(EnumSet.of(Music,Review),1200L,manager.producers.get(0),new BigDecimal("2.50"),44100);

        int count = manager.getAudios().size();
        assertEquals(1,count);

    }

    @Test
    void getVideos(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");

        manager.einfuegenVideo(EnumSet.of(Music,Review),1200L,manager.producers.get(0),new BigDecimal("2.50"),44100);

        int count = manager.getVideos().size();
        assertEquals(1,count);

    }

    @Test
    void getAudiosVideos(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");

        manager.einfuegenAudioVideo(EnumSet.of(Music,Review),1200L,manager.producers.get(0),new BigDecimal("2.50"),44100, 44100);

        int count = manager.getAudiosVideos().size();
        assertEquals(1,count);

    }
    @Test
    void getAudios_notChangable_clear() {
        Manager manager = new Manager();
        manager.createProducer("Jessie");

        manager.einfuegenAudio(
                EnumSet.of(Tag.Music),
                1000L,
                manager.producers.get(0),
                new BigDecimal("1.00"),
                44100
        );

        List<ImplAudio> list = manager.getAudios();
        assertThrows(UnsupportedOperationException.class, list::clear);
    }

    @Test
    void getProducerMediaCount_oneProducerOneAudio_returnsOne() {
        Manager manager = new Manager();

        manager.createProducer("Jessie");

        manager.einfuegenAudio(
                EnumSet.of(Tag.Music),
                1000L,
                manager.producers.get(0),
                new BigDecimal("1.00"),
                44100
        );

        Map<String, Integer> result = manager.getProducersMediaCount();

        assertEquals(1, result.get("Jessie"));
    }




    @Test
    void getUsedTags_functional() {
        Manager manager = new Manager();
        manager.createProducer("Jessie");

        manager.einfuegenAudio(
                EnumSet.of(Tag.Music),
                1000L,
                manager.producers.get(0),
                new BigDecimal("1.00"),
                44100
        );

        Set<Tag> used = manager.getUsedTags();

        assertTrue(used.contains(Tag.Music));
    }

    @Test
    void getUnusedTags_functional() {
        Manager manager = new Manager();
        manager.createProducer("Jessie");

        manager.einfuegenAudio(
                EnumSet.of(Tag.Music),
                1000L,
                manager.producers.get(0),
                new BigDecimal("1.00"),
                44100
        );

        Set<Tag> unused = manager.getUnusedTags();

        assertFalse(unused.contains(Tag.Music));
    }



    //Tests - Update - aendern
    //Eventuell noch für null Werte erstellen

    @Test
    void aendernAudio_functional(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");

        manager.einfuegenAudio(
                EnumSet.of(Tag.Music),
                1000L,
                manager.producers.get(0),
                new BigDecimal("1.00"),
                44100
        );
        int count = manager.audios.getFirst().getAccessCount();
        manager.aendernAccessCount(manager.audios.getFirst().getAddress());
        int after = manager.audios.getFirst().getAccessCount();
        assertEquals(count+1,after);

    }

    @Test
    void aendernVideo_functional(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");

        manager.einfuegenVideo(
                EnumSet.of(Tag.Music),
                1000L,
                manager.producers.get(0),
                new BigDecimal("1.00"),
                44100
        );
        int count = manager.videos.getFirst().getAccessCount();
        manager.aendernAccessCount(manager.videos.getFirst().getAddress());
        int after = manager.videos.getFirst().getAccessCount();
        assertEquals(count+1,after);

    }

    @Test
    void aendernAudioVideo_functional(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");

        manager.einfuegenAudioVideo(
                EnumSet.of(Tag.Music),
                1000L,
                manager.producers.get(0),
                new BigDecimal("1.00"),
                44100,
                44100
        );
        int count = manager.audiosVideos.getFirst().getAccessCount();
        manager.aendernAccessCount(manager.audiosVideos.getFirst().getAddress());
        int after = manager.audiosVideos.getFirst().getAccessCount();
        assertEquals(count+1,after);

    }






    //CRUD - Delete
    //deleteProducer
    @Test
    void deleteProducer_functional(){
        Manager manager = new Manager();
        manager.createProducer("test");

        int before = manager.producers.size();
        manager.deleteProducer("test");
        int after = manager.producers.size();

        assertEquals(before-1,after);

    }

    @Test
    void deleteProducer_nullName(){
        Manager manager = new Manager();
        manager.createProducer("test");

        boolean result = manager.deleteProducer(null);
        assertFalse(result);

    }


    @Test
    void deleteProducer_notExistingProducer(){
        Manager manager = new Manager();
        manager.createProducer("test");

        boolean result = manager.deleteProducer("test2");

        assertFalse(result);
    }

    //deleteAudio
    @Test
    void deleteAudio_functional(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");

        manager.einfuegenAudio(
                EnumSet.of(Tag.Music),
                1000L,
                manager.producers.get(0),
                new BigDecimal("1.00"),
                44100
        );
        int before = manager.audios.size();
        manager.deleteAudio(manager.audios.get(0).getAddress());
        int after = manager.audios.size();

        assertEquals(before-1,after);

    }

    @Test
    void deleteAudio_nullName(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");

        manager.einfuegenAudio(
                EnumSet.of(Tag.Music),
                1000L,
                manager.producers.get(0),
                new BigDecimal("1.00"),
                44100
        );

       boolean b =  manager.deleteAudio(null);
       assertFalse(b);

    }

    @Test
    void deleteAudio_notExistingProducer(){
        Manager manager = new Manager();
        manager.createProducer("test");

        manager.einfuegenAudio(
                EnumSet.of(Tag.Music),
                1000L,
                manager.producers.get(0),
                new BigDecimal("1.00"),
                44100
        );

        boolean result = manager.deleteAudio("Media-2");
        assertFalse(result);
    }

    //deleteVideo
    @Test
    void deleteVideo_functional(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");

        manager.einfuegenVideo(
                EnumSet.of(Tag.Music),
                1000L,
                manager.producers.get(0),
                new BigDecimal("1.00"),
                44100
        );
        int before = manager.videos.size();
        manager.deleteVideo(manager.videos.get(0).getAddress());
        int after = manager.videos.size();

        assertEquals(before-1,after);

    }

    @Test
    void deleteVideo_nullName(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");

        manager.einfuegenVideo(
                EnumSet.of(Tag.Music),
                1000L,
                manager.producers.get(0),
                new BigDecimal("1.00"),
                44100
        );

        boolean b =  manager.deleteVideo(null);
        assertFalse(b);

    }

    @Test
    void deleteVideo_notExistingProducer(){
        Manager manager = new Manager();
        manager.createProducer("test");

        manager.einfuegenVideo(
                EnumSet.of(Tag.Music),
                1000L,
                manager.producers.get(0),
                new BigDecimal("1.00"),
                44100
        );

        boolean result = manager.deleteVideo("Media-2");
        assertFalse(result);
    }

    //deleteAudioVideo
    @Test
    void deleteAudioVideo_functional(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");

        manager.einfuegenAudioVideo(
                EnumSet.of(Tag.Music),
                1000L,
                manager.producers.get(0),
                new BigDecimal("1.00"),
                44100,
                44100
        );
        int before = manager.audiosVideos.size();
        manager.deleteAudioVideo(manager.audiosVideos.get(0).getAddress());
        int after = manager.audiosVideos.size();

        assertEquals(before-1,after);

    }

    @Test
    void deleteAudioVideo_nullName(){
        Manager manager = new Manager();
        manager.createProducer("Jessie");

        manager.einfuegenAudioVideo(
                EnumSet.of(Tag.Music),
                1000L,
                manager.producers.get(0),
                new BigDecimal("1.00"),
                44100,
                44100
        );

        boolean b =  manager.deleteAudioVideo(null);
        assertFalse(b);

    }

    @Test
    void deleteAudioVideo_notExistingProducer(){
        Manager manager = new Manager();
        manager.createProducer("test");

        manager.einfuegenAudioVideo(
                EnumSet.of(Tag.Music),
                1000L,
                manager.producers.get(0),
                new BigDecimal("1.00"),
                44100,
                44100
        );

        boolean result = manager.deleteAudioVideo("Media-2");
        assertFalse(result);
    }
}