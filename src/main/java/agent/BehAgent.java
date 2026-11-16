package agent;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import jade.core.Agent;
import jade.core.behaviours.Behaviour;
import jade.core.behaviours.CyclicBehaviour;
import jade.core.behaviours.OneShotBehaviour;
import jade.core.behaviours.TickerBehaviour;
import jade.core.behaviours.WakerBehaviour;
import jade.domain.introspection.SuspendedAgent;

/**
 * BehAgent
 */
public class BehAgent extends Agent {

    @Override
    protected void setup() {
        String objectif = null;
        if (this.getArguments() != null && this.getArguments().length>0) {
            objectif = (String) this.getArguments()[0];
        }

        System.out.println("Initialization de l'agent " + this.getAID().getName());
        System.out.println("A faire: " + objectif);

        // // Behaviours
        // addBehaviour(new Behaviour() {
        //     private double racine = 0, nombre = 2.0, precis = 0.001;
        //     @Override
        //     public boolean done() {
        //         System.out.println("[GENERIC BEHAVIOR] La racine carree de " + nombre + " est : " + racine);
        //         return (racine*racine >= nombre);
        //     }
        //     @Override
        //     public void action() {
        //         racine = racine + precis;
        //     }
        // });

        addBehaviour(new OneShotBehaviour() {
            private double racine = 0, nombre = 2.0;
            @Override
            public void action() {
                racine = Math.sqrt(nombre);
                System.out.println("[ONE SHOT] La racine est : " + racine);
            }
        });

        // addBehaviour(new CyclicBehaviour() { // requires PARALLEL BEHAVIOR
        //     private double racine = 0, nombre = 2.0;
        //     @Override
        //     public void action() {
        //         racine = Math.sqrt(nombre);
        //         System.out.println("[CYCLIC] La racine de " + nombre + " est : " + racine);
        //         nombre++;
        //     }
        // });
        //
        // addBehaviour(new TickerBehaviour(this, 3000) {
        //     private double racine = 0, nombre = 2.0;
        //     @Override
        //     protected void onTick() {
        //         racine = Math.sqrt(nombre);
        //         System.out.println("[TICKING] La racine de " + nombre + " est : " + racine);
        //         nombre++;
        //     }
        // });
    }
}
