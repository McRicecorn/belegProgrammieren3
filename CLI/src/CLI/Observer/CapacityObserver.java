package CLI.Observer;

import domainLogic.Manager;

import observer.Observer;
public class CapacityObserver implements Observer {

    private final Manager manager;
    private boolean warningShown = false;

    public CapacityObserver(Manager manager) {
        this.manager = manager;
        this.manager.addObserver(this);
    }

    @Override
    public void update() {
        long used = manager.getBelegeteKapazitaet();
        long total = manager.getGesamtKapazitaet();

        if (!warningShown && used >= total * 0.9) {
            System.out.println("Mind. 90% Kapazität erreicht!");
            warningShown = true;
        }
    }
}

