package CLI.eventHandler;

import CLI.eventListener.CreateProducerListener;
import CLI.eventListener.InsertAudioListener;
import event.CreateProducerEvent;
import event.InsertAudioEvent;

import java.util.LinkedList;
import java.util.List;

public class CreateProducerEventHandler {
    private List<CreateProducerListener> listenerList = new LinkedList<>();
    public void addListener(CreateProducerListener listener){
        listenerList.add(listener);
    }
    public void removeListener(CreateProducerListener listener){
        listenerList.remove(listener);
    }
    public boolean handleEvent(CreateProducerEvent event){
        boolean result = false;
        for (CreateProducerListener listener : listenerList) {
            result &= listener.onEvent(event);

        }
        return result;
    }
}
