package event.Listener;

import event.InsertAudioEvent;
import event.InsertAudioVideoEvent;

public interface AudioVideoListener {
    boolean onEvent(InsertAudioVideoEvent event);
}
