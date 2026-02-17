package CLI.eventListener;

import domainLogic.Manager;
import event.CreateProducerEvent;

import event.Listener.ProducerEventListener;

public class CreateProducerListener implements ProducerEventListener {
    private Manager manager;

    public CreateProducerListener(Manager manager) {
        this.manager = manager;
    }

    @Override
    public boolean onEvent(CreateProducerEvent event) {
        return this.manager.createProducer(event.getProducerName());

    }
}
