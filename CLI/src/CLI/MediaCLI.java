package CLI;


//2 Beobachter (nicht Teil der GL):
//1. Meldung, wenn 90% der Kapazität überschritten
//2. Meldung, wenn Änderung an vorhandenen Tags

//UI ist zustandsbasiert(CRUD)
//Jeder Befehl mit Zeilenwechsel abgeschlossen
//Menüführung, insbesondere mit mehreren Tokens, nicht erwünscht
//Bedienfehler soll keine unkontrolliertren Zustände erzeugen

//Anwendungstart sollen die Argumente ausgelesen werden
//Zahl == Kapazität, TCP oder UDP -> Client als entsprechendes Protokoll starten
//kann davon ausgehen, dass Server bereits läuft und an ihm die Kapazität gesetzt wurde

//Befehlssätze
// :c Wechsel in den Einfügemodus
// :r Wechsel in den Anzeigemodus
// :u Wechsel in den Änderungsmodus
// :d Wechsel in den Löschmodus
// :p Wechsel in den Persistenzmodus
// :x beendet die Anwendung


import CLI.eventHandler.CreateProducerEventHandler;
import CLI.eventHandler.InsertAudioVideoEventHandler;
import CLI.eventHandler.InsertVideoEventHandler;
import CLI.eventListener.CreateProducerListener;
import CLI.eventListener.InsertAudioListener;
import CLI.eventListener.InsertAudioVideoListener;
import CLI.eventListener.InsertVideoListener;
import contract.Tag;
import contract.Uploader;
import domainLogic.*;

import java.math.BigDecimal;
import java.util.EnumSet;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import CLI.eventHandler.InsertAudioEventHandler;
import event.CreateProducerEvent;
import event.InsertAudioEvent;
import event.InsertAudioVideoEvent;
import event.InsertVideoEvent;

//ist event source
//hat die event handler
//Eventobjekt serializable, damit es gespeichert werden kann //UID
//Klasse für Eventobjekt, eventhandler, eventlistener

//Generic VContainer, für Medien?
//Wildcards für Abrufe? lower bound und upper bound?
//Sets für tags, produzenten, medien? -> keine Duplikate, schnelle Suche
//thread.sleep() , simulieren dass es kompliziert ist
//syncronized = nebenläufig?
public class MediaCLI {

    private final InsertAudioEventHandler audioHandler = new InsertAudioEventHandler();
    private final InsertVideoEventHandler videoHandler = new InsertVideoEventHandler();
    private final InsertAudioVideoEventHandler audioVideoHandler = new InsertAudioVideoEventHandler();
    private final CreateProducerEventHandler createProducerHandler = new CreateProducerEventHandler();
    private final Manager manager;
    private final Scanner scanner = new Scanner(System.in);
    private Mode currentMode = Mode.MENU;


    enum Mode {
        MENU, CREATE, READ, UPDATE, DELETE, PERSIST
    }

    public MediaCLI(Manager manager) {
        this.manager = manager;
        this.audioHandler.addListener(new InsertAudioListener(manager));
        this.videoHandler.addListener(new InsertVideoListener(manager));
        this.audioVideoHandler.addListener(new InsertAudioVideoListener(manager));
        this.createProducerHandler.addListener(new CreateProducerListener(manager));
    }

    public void start() {
        System.out.println("MediaCLI started");

        while (true) {
            String input = scanner.nextLine().trim();
            //bei Erfolgreichem Moduswechsel wird loop wiederholt
            if (input.startsWith(":")) {
                changeMode(input);
                continue;
            }

            handleInput(input);
        }
    }

    private void changeMode(String command) {
        switch (command.toLowerCase()) {
            case ":c" -> currentMode = Mode.CREATE;
            case ":r" -> currentMode = Mode.READ;
            case ":u" -> currentMode = Mode.UPDATE;
            case ":d" -> currentMode = Mode.DELETE;
            case ":p" -> currentMode = Mode.PERSIST;
            case ":x" -> {
                System.out.println("Beende CLI.");
                System.exit(0);
            }
            default -> System.out.println("Unbekannter Modus.");
        }
    }
    private void handleInput(String input) {
        switch (currentMode) {
            case CREATE -> handleCreate(input);
            case READ -> handleRead(input);
            case UPDATE -> handleUpdate(input);
            case DELETE -> handleDelete(input);
            case PERSIST -> handlePersist(input);
            default -> System.out.println("Bitte zuerst einen Modus wählen.");
        }
    }

    private void handleCreate(String input) {
        if(input.isBlank()){
            System.out.println("Leere Eingabe ");
            return;
        }
        String[] tokens = input.split(" ");
        if(tokens.length == 1){
            insertProducer(tokens[0]);
        }
        else {
            insertMedia(tokens);
        }
    }

    private void insertProducer(String name) {
        CreateProducerEvent event = new CreateProducerEvent(name);
        boolean success = createProducerHandler.handleEvent(event);
        if(success){
            System.out.println("Produzent erstellt.");
        }
        else {
            System.out.println("Produzent konnte nicht erstellt werden");
        }
    }

    private void insertMedia(String[] tokens) {
        try {
            String mediaType = tokens[0];
            String producerName = tokens[1];
            String tagString = tokens[2];
            long size = Long.parseLong(tokens[3]);
            BigDecimal cost = new BigDecimal(tokens[4]);

            Uploader uploader = findUploaderByName(producerName);
            if (uploader == null) {
                System.out.println("Produzent nicht gefunden.");
                return;
            }

            Set<Tag> tags = parseTags(tagString);

            switch (mediaType.toLowerCase()) {
                case "audio" -> {
                    int samplingRate = tokens.length > 5 ? Integer.parseInt(tokens[5]) : 44100;

                    InsertAudioEvent event = new InsertAudioEvent(tags, size, uploader, cost, samplingRate);
                    boolean success = audioHandler.handleEvent(event);
                    if(success){
                        System.out.println("Audio erfolgreich eingefügt.");
                    }
                    else {
                        System.out.println("Audio konnte nicht eingefügt werden.");
                    }

                }

                case "video" -> {
                    int resolution = tokens.length > 5 ? Integer.parseInt(tokens[5]) : 720;
                    InsertVideoEvent event = new InsertVideoEvent(tags, size, uploader, cost, resolution);
                    boolean success = videoHandler.handleEvent(event);
                    if (success){
                        System.out.println("Video erfolgreich eingefügt.");
                    }
                    else {
                        System.out.println("Video konnte nicht eingefügt werden.");
                    }
                }

                case "audiovideo" -> {
                    int samplingRate = tokens.length > 5 ? Integer.parseInt(tokens[5]) : 44100;
                    int resolution = tokens.length > 6 ? Integer.parseInt(tokens[6]) : 720;
                    InsertAudioVideoEvent event = new InsertAudioVideoEvent(tags, size, uploader, cost, samplingRate, resolution);
                    boolean success = audioVideoHandler.handleEvent(event);
                    if (success){
                        System.out.println("AudioVideo erfolgreich eingefügt.");
                    }
                    else {
                        System.out.println("AudioVideo konnte nicht eingefügt werden.");
                    }
                }

                default -> System.out.println("Unbekannter Medientyp.");
            }

        } catch (Exception e) {
            System.out.println("Ungültige Eingabe.");
        }




    }
    private void handleRead(String input) {
        if (input.isBlank()) {
            System.out.println("Leere Eingabe.");
            return;
        }

        String[] tokens = input.split(" ");

        switch (tokens[0].toLowerCase()) {

            case "uploader" -> displayUploader();

            case "content" -> {
                //Alle oder Je nach gewähltem Typ
                if (tokens.length == 1) {
                    displayAllContent();
                } else {
                    displayFilteredContent(tokens[1]);
                }
            }

            case "tag" -> {
                if (tokens.length < 2) {
                    System.out.println("Bitte i oder e angeben.");
                    return;
                }
                displayTags(tokens[1]);
            }

            default -> System.out.println("Unbekannter Anzeige-Befehl.");
        }
    }


    private void handleUpdate(String input) {
        if (input.isBlank()) {
            System.out.println("Eingabe Leer");
            return;
        }

        boolean success = manager.aendernAccessCount(input);
        if(success){
            System.out.println("Abruf erhöht für die Adresse");
        }
        else {
            System.out.println("Adresse nicht gefunden");
        }
    }

    private void handleDelete(String input) {

        if (input.isBlank()) {
            System.out.println("Bitte Name oder Abrufadresse angeben.");
            return;
        }

        boolean mediaDelete = manager.deleteMedia(input);
        if (mediaDelete) {
            System.out.println("Mediadatei gelöscht: " + input);
            return;
        }

        boolean producerDeleted = manager.deleteProducer(input);
        if (producerDeleted) {
            System.out.println("Produzent gelöscht: " + input);
            return;
        }

        System.out.println("Kein Produzent oder Mediadatei gefunden.");
    }

    private void handlePersist(String input) {}


    //Hilfsfunktionen:
    private Uploader findUploaderByName(String name) {
        for (ImplUploader uploader : manager.getProducers()) {
            if (uploader.getName().equals(name)) {
                return uploader;
            }
        }
        return null;
    }
    private Set<Tag> parseTags(String tagString) {
        if (tagString.equals(",")) {
            return EnumSet.noneOf(Tag.class);
        }

        Set<Tag> tags = EnumSet.noneOf(Tag.class);
        String[] tagTokens = tagString.split(",");

        for (String t : tagTokens) {
            tags.add(Tag.valueOf(t));
        }

        return tags;
    }

    private void printResult(boolean success) {
        if (success) {
            System.out.println("Media erfolgreich eingefügt.");
        } else {
            System.out.println("Media konnte nicht eingefügt werden.");
        }
    }


    private void displayUploader() {
        //Eventuell eine 2D-List?
        Map<String, Integer> map = manager.getProducersMediaCount();

        if (map.isEmpty()) {
            System.out.println("Keine Produzenten vorhanden.");
            return;
        }

        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
    private void displayAllContent() {
        for(ImplAudio audio : manager.getAudios()){
            System.out.println(
                    audio.getAddress() +
                            " | verfügbar: " +
                            audio.getAvailability().getSeconds() +
                            "s | Aufrufe: " +
                            audio.getAccessCount());
        }
        for(ImplVideo video : manager.getVideos()){
            System.out.println(
                    video.getAddress() +
                            " | verfügbar: " +
                            video.getAvailability().getSeconds() +
                            "s | Aufrufe: " +
                            video.getAccessCount());
        }
        for(ImplAudioVideo audioVideo : manager.getAudiosVideos()){
            System.out.println(
                    audioVideo.getAddress() +
                            " | verfügbar: " +
                            audioVideo.getAvailability().getSeconds() +
                            "s | Aufrufe: " +
                            audioVideo.getAccessCount());
        }
    }
    private void displayFilteredContent(String type) {
        switch (type.toLowerCase()) {
            case "audio":
                    for(ImplAudio audio : manager.getAudios()){
                        System.out.println(
                                audio.getAddress() +
                                " | verfügbar: " +
                                audio.getAvailability().getSeconds() +
                                "s | Aufrufe: " +
                                audio.getAccessCount());
                    }
                    break;

            case "video":
                for(ImplVideo video : manager.getVideos()){
                    System.out.println(
                            video.getAddress() +
                                    " | verfügbar: " +
                                    video.getAvailability().getSeconds() +
                                    "s | Aufrufe: " +
                                    video.getAccessCount());
                }
                break;

            case "audiovideo":
                for(ImplAudioVideo audioVideo : manager.getAudiosVideos()){
                    System.out.println(
                            audioVideo.getAddress() +
                                    " | verfügbar: " +
                                    audioVideo.getAvailability().getSeconds() +
                                    "s | Aufrufe: " +
                                    audioVideo.getAccessCount());
                }
                break;

            default :
                    System.out.println("Unbekannter Typ.");
                    break;
        }
    }

    private void displayTags(String mode) {
        switch (mode.toLowerCase()) {

            case "i" -> {
                Set<Tag> used = manager.getUsedTags();
                if (used.isEmpty()) {
                    System.out.println("Keine verwendeten Tags.");
                } else {
                    used.forEach(System.out::println);
                }
            }

            case "e" -> {
                Set<Tag> unused = manager.getUnusedTags();
                if (unused.isEmpty()) {
                    System.out.println("Keine freien Tags.");
                } else {
                    unused.forEach(System.out::println);
                }
            }

            default -> System.out.println("Nur i oder e erlaubt.");
        }
    }




}