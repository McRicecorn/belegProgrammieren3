import CLI.MediaCLI;
import CLI.Observer.CapacityObserver;
import CLI.Observer.TagObserver;
import domainLogic.Manager;

import javax.print.attribute.standard.Media;

public class mainCLI {
    public static void main(String[] args) {
        Manager manager = new Manager();
        manager.addObserver(new CapacityObserver(manager));
        manager.addObserver(new TagObserver(manager));

        MediaCLI cli = new MediaCLI(manager);
        //in MediaCLI kann add methoden für handler und listener
        cli.start();
    }
}
