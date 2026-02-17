package CLI.eventListener;

import event.InsertAudioEvent;
import domainLogic.Manager;
import event.Listener.AudioEventListener;

public class InsertAudioListener implements AudioEventListener {
    private Manager manager;

    public InsertAudioListener(Manager manager) {
        this.manager = manager;
    }

    @Override
    public boolean onEvent(InsertAudioEvent event) {
       return this.manager.einfuegenAudio(event.getTags(), event.getSize(), event.getUploader(), event.getCost(), event.getSamplingRate());
    }
}
