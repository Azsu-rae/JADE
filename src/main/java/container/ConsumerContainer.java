package container;

import jade.core.ProfileImpl;
import jade.core.Profile;
import jade.core.Runtime;
import jade.wrapper.AgentContainer;
import jade.wrapper.AgentController;
import jade.wrapper.ControllerException;


/**
 * SimpleContainer
 */
public class ConsumerContainer {

    public static void main(String[] args) {

        // JVM singleton for creating containers
    	Runtime runtime = Runtime.instance();

        // container profile
    	ProfileImpl profile = new ProfileImpl();
    	profile.setParameter(Profile.MAIN_HOST, "localhost");
    	profile.setParameter(Profile.MAIN_PORT, "1099");
        profile.setParameter(Profile.PLATFORM_ID, "172.17.0.1:1099/JADE"); // confusing

        // container in question
    	AgentContainer container = runtime.createAgentContainer(profile);
    	try {
            AgentController consumerAgent = container.createNewAgent(
                    "consumer",  // agent's local name
                    "agent.ConsumerAgent1",
                    new Object[] {"JAVA pour les nuls"}
            );
            consumerAgent.start();
    		container.start(); // may be deprecated and redundant (createAgentContainer starts the container)
    	} catch (ControllerException e) {
            System.err.println("LAJDSHFLJDSALFJASDHF");
            e.printStackTrace();
    	}
    	
    }
}
