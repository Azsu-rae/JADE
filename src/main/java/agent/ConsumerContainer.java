package agent;

import jade.core.ProfileImpl;
import jade.core.Profile;
import jade.core.Runtime;
import jade.wrapper.AgentContainer;
import jade.wrapper.AgentController;
import jade.wrapper.ControllerException;
import jade.wrapper.StaleProxyException;


/**
 * SimpleContainer
 */
public class ConsumerContainer {

    public static void main(String[] args) {

    	Runtime runtime = Runtime.instance();
    	ProfileImpl profile = new ProfileImpl();
    	profile.setParameter(Profile.MAIN_HOST, "localhost");
    	profile.setParameter(Profile.MAIN_PORT, "1099");
        profile.setParameter(Profile.PLATFORM_ID, "172.17.0.1:1099/JADE");
    	AgentContainer container = runtime.createAgentContainer(profile);
    	try {
            AgentController consumerAgent = container.createNewAgent("consumer", "agent.ConsumerAgent1", new Object[] {"JAVA pour les nuls"});
            consumerAgent.start();
    		container.start();
    	} catch (ControllerException e) {
            System.err.println("LAJDSHFLJDSALFJASDHF");
            e.printStackTrace();
    	}
    	
    }
}
