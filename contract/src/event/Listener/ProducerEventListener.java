package event.Listener;

import event.CreateProducerEvent;

public interface ProducerEventListener {
    boolean onEvent(CreateProducerEvent event);
}
