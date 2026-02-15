package observer;

public interface subject {
    void addObserver(Observer observer);
    void removeObserver(Observer observer);
    void notifyObservers();
    
}
