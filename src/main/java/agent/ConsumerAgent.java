package agent;

import jade.core.Agent;
import jade.core.Location;

// this.getArguments()[0];

public class ConsumerAgent extends Agent {

    // initializes the agent with behaviors, intentions, and goals
    @Override protected void setup() {
        System.out.println("Hello! consumer agent  " + getAID().getName() + " is ready.");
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
        System.out.println("Avant de migrer,");
        System.out.println("Executer les taches ...SALAM 3ALEIKOUMConsumerAgent.java");
    }

    // automatically runs before migration
    @Override public void afterMove() {
        System.out.println("Apres migration,");
        System.out.println("Executer les taches ...BKAOU 3LA KHEIR");
    }

}
