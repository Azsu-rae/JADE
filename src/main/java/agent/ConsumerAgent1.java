package agent;

import jade.core.Agent;
import jade.core.Location;
import jade.wrapper.ControllerException;

// this.getArguments()[0];

public class ConsumerAgent1 extends Agent {

    // initializes the agent with behaviors, intentions, and goals
    @Override protected void setup() {
        System.out.println("Hello! consumer agent  " + getAID().getName() + " is ready.");
        String bookName = null;
        if (this.getArguments().length == 1) {
            bookName = (String) this.getArguments()[0];
            System.out.println("Je voudrais acheter le livre : " + bookName);
        } else {
            System.out.println("Pas besoin de livre");
        }
    }

    // executes tasks before agent's destruction
    @Override protected void takeDown() {
        System.out.println("consumer agent  " + getAID().getName() + " terminating.");
    }

    // end of agent's lifecycle, automatically calls takeDown
    @Override public void doDelete() {}

    // allows agent to migrate from the starting container to the destination container
    @Override public void doMove(Location destination) {}

    // automatically runs before migration
    @Override public void beforeMove() {
        try {
            System.out.println("Avant de migrer de " + this.getContainerController().getContainerName());
        } catch (ControllerException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        System.out.println("Executer les taches ...SALAM 3ALEIKOUMConsumerAgent.java");
    }

    // automatically runs before migration
    @Override public void afterMove() {
        System.out.println("Apres migration,");
        System.out.println("Executer les taches ...BKAOU 3LA KHEIR");
    }

}
