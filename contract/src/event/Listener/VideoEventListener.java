package event.Listener;

import event.InsertVideoEvent;

public interface VideoEventListener {
    boolean onEvent(InsertVideoEvent event);
}
