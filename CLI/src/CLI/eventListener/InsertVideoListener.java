package CLI.eventListener;

import domainLogic.Manager;
import event.InsertVideoEvent;
import event.Listener.VideoEventListener;

public class InsertVideoListener implements VideoEventListener{
    private Manager manager;

    public InsertVideoListener(Manager manager) {
        this.manager = manager;
    }

    @Override
    public boolean onEvent(InsertVideoEvent event) {
        return this.manager.einfuegenVideo(event.getTags(), event.getSize(), event.getUploader(), event.getCost(), event.getResolution());
    }
}
