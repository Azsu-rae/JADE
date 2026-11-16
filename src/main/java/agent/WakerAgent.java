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
public class WakerAgent extends Agent {

    @Override
    protected void setup() {
        String objectif = null;
        if (this.getArguments() != null && this.getArguments().length>0) {
            objectif = (String) this.getArguments()[0];
        }

        System.out.println("Initialization de l'agent " + this.getAID().getName());
        System.out.println("A faire: " + objectif);

        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy:HH:mm");
        final Date date;
        try {
            date = dateFormat.parse("10/11/2026:09:16");
        } catch (ParseException e) {
            throw new RuntimeException("HAHA");
        }

        addBehaviour(new WakerBehaviour(this, date) {
            private double racine = 0, nombre = 2.0;
            @Override
            protected void onWake() {
                racine = Math.sqrt(nombre);
                System.out.println("[" + date + "] La racine de " + nombre + " est : " + racine);
                nombre++;
            }
        });
    }
}
