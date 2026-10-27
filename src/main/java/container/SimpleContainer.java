package container;

import jade.core.ProfileImpl;
import jade.core.Profile;
import jade.core.Runtime;
import jade.wrapper.AgentContainer;


/**
 * SimpleContainer
 */
public class SimpleContainer {

    public static void main(String[] args) {

    	Runtime runtime = Runtime.instance();
    	ProfileImpl profile = new ProfileImpl();
    	profile.setParameter(Profile.MAIN_HOST, "localhost");
    	profile.setParameter(Profile.MAIN_PORT, "1099");
  	profile.setParameter(Profile.PLATFORM_ID, "172.17.0.1:1099/JADE");
    	AgentContainer container = runtime.createAgentContainer(profile);
    	try {
    		container.start();
    	} catch (Exception e) {
    		
    	}
    	
    }
}
