package event;

public class CreateProducerEvent implements Event {
    private final String producerName;

    public CreateProducerEvent( String producerName) {
        this.producerName = producerName;
    }


    public String getProducerName() {
        return producerName;
    }
}
