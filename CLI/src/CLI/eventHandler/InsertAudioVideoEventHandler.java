package CLI.eventHandler;

import CLI.eventListener.InsertAudioVideoListener;
import event.InsertAudioVideoEvent;

import java.util.LinkedList;
import java.util.List;

public class InsertAudioVideoEventHandler {
    private List<InsertAudioVideoListener> listenerList = new LinkedList<>();
    public void addListener(InsertAudioVideoListener listener){
        listenerList.add(listener);
    }
    public void removeListener(InsertAudioVideoListener listener){
        listenerList.remove(listener);
    }
    public boolean handleEvent(InsertAudioVideoEvent event){
        boolean result = false;
        for (InsertAudioVideoListener listener : listenerList) {
            result &= listener.onEvent(event);
        }
        return result;
    }
}
