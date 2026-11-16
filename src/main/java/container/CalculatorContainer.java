package container;

import jade.wrapper.AgentContainer;
import jade.wrapper.AgentController;
import jade.wrapper.StaleProxyException;
import jade.core.Runtime;
import jade.core.Profile;
import jade.core.ProfileImpl;

/**
 * CalculatorContainer
 */
public class CalculatorContainer {

    public static void main(String[] args) {
        Runtime runtime = Runtime.instance();
        ProfileImpl profile = new ProfileImpl();
        profile.setParameter(Profile.MAIN_HOST, "localhost");

        AgentContainer container = runtime.createAgentContainer(profile);
        Object[] agentArgs = new Object[] {"Calcul de la racine carree"};

        try {
            AgentController behAgent = container.createNewAgent("calculateur2", "agent.BehAgent", agentArgs);
            behAgent.start();
        } catch (StaleProxyException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
}
