package CLI.events;

import event.InsertAudioEvent;
import domainLogic.Manager;
import event.AudioEventListener;

public class InsertAudioListener implements AudioEventListener {
    private Manager manager;

    public InsertAudioListener(Manager manager) {
        this.manager = manager;
    }

    @Override
    public void onEvent(InsertAudioEvent event) {
        this.manager.einfuegenAudio(event.getTags(), event.getSize(), event.getUploader(), event.getCost(), event.getSamplingRate());
    }
}
