package CLI.eventHandler;


import event.InsertAudioEvent;
import CLI.events.InsertAudioListener;
import java.util.LinkedList;
import java.util.List;


public class InsertAudioEventHandler {
    private List<InsertAudioListener> listenerList = new LinkedList<>();
    public void addListener(InsertAudioListener listener){
        listenerList.add(listener);
    }
    public void removeListener(InsertAudioListener listener){
        listenerList.remove(listener);
    }
    public void handleEvent(InsertAudioEvent event){
        for (InsertAudioListener listener : listenerList) {
            listener.onEvent(event);
        }
    }
}
