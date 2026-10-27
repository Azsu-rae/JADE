package container;

import jade.core.ProfileImpl;
import jade.core.Runtime;
import jade.wrapper.AgentContainer;


/**
 * SMAMainContainer
 */
public class SMAMainContainer {

    public static void main(String[] args) {

    	Runtime runtime = Runtime.instance();
    	ProfileImpl profile = new ProfileImpl();
    	profile.setParameter(profile.GUI, "true");
    	AgentContainer mainContainer = runtime.createMainContainer(profile);
    	try {
    		mainContainer.start();
    	} catch (Exception e) {

    	}
    	
    }
}
