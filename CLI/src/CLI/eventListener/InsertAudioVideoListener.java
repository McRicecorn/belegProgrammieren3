package CLI.eventListener;

import domainLogic.Manager;

import event.InsertAudioVideoEvent;
import event.Listener.AudioVideoListener;

public class InsertAudioVideoListener implements AudioVideoListener {
    private Manager manager;

    public InsertAudioVideoListener(Manager manager) {
        this.manager = manager;
    }

    @Override
    public boolean onEvent(InsertAudioVideoEvent event) {
        return this.manager.einfuegenAudioVideo(event.getTags(), event.getSize(), event.getUploader(), event.getCost(), event.getSamplingRate(), event.getResolution());
    }
}
