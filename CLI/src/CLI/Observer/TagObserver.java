package CLI.Observer;

import contract.Tag;
import domainLogic.Manager;
import observer.Observer;

import java.util.HashSet;
import java.util.Set;

public class TagObserver implements Observer {
    private Set<Tag> oldTags = new HashSet<>();
    private final Manager manager;

    public TagObserver(Manager manager) {
        this.manager = manager;
        this.manager.addObserver(this);
        this.oldTags = new HashSet<>(manager.getUsedTags());
    }

    @Override
    public void update() {
        Set<Tag> currentTags = manager.getUsedTags();

        if (!currentTags.equals(oldTags)) {
            System.out.println("Tags geändert: " + currentTags);
            oldTags = new HashSet<>(currentTags);
        }
    }
}