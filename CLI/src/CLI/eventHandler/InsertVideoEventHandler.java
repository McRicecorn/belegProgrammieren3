package CLI.eventHandler;

import CLI.eventListener.InsertVideoListener;
import event.InsertVideoEvent;

import java.util.LinkedList;
import java.util.List;

public class InsertVideoEventHandler {
    private List<InsertVideoListener> listenerList = new LinkedList<>();
    public void addListener(InsertVideoListener listener){
        listenerList.add(listener);
    }
    public void removeListener(InsertVideoListener listener){
        listenerList.remove(listener);
    }
    public boolean handleEvent(InsertVideoEvent event){
        boolean result = false;
        for (InsertVideoListener listener : listenerList) {
            result &= listener.onEvent(event);

        }
        return result;
    }
}
