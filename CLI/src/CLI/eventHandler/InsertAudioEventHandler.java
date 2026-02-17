package CLI.eventHandler;


import event.InsertAudioEvent;
import CLI.eventListener.InsertAudioListener;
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
    public boolean handleEvent(InsertAudioEvent event){
        boolean result = false;

        for (InsertAudioListener listener : listenerList) {

            result &= listener.onEvent(event);
        }
        return result;
    }
}
