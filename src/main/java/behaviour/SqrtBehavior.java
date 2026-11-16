package behaviour;

import jade.core.behaviours.Behaviour;

/**
 * SqrtBehavior
 */
public class SqrtBehavior extends Behaviour {

    private double racine, nombre, precis;
    public SqrtBehavior(double nombre, double precis) {
        this.nombre = nombre;
        this.precis = precis;
    }

    @Override
    public boolean done() {
        System.out.println("[GENERIC BEHAVIOR] La racine carree de " + nombre + " est : " + racine);
        return (racine*racine >= nombre);
    }

    @Override
    public void action() {
        racine = Math.sqrt(nombre);
        System.out.println("[CYCLIC] La racine de " + nombre + " est : " + racine);
        nombre++;
    }
}
