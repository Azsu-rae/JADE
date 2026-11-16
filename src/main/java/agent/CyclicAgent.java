package agent;


import jade.core.Agent;

/**
 * BehAgent
 */
public class CyclicAgent extends Agent {

    @Override
    protected void setup() {
        String objectif = null;
        if (this.getArguments() != null && this.getArguments().length>0) {
            objectif = (String) this.getArguments()[0];
        }

        System.out.println("Initialization de l'agent " + this.getAID().getName());
        System.out.println("A faire: " + objectif);

        // Behaviours
        addBehaviour(new behaviour.SqrtBehavior(2.0, 0.001));
    }
}
