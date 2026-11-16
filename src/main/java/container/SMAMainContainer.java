package container;

import jade.core.AID;
import jade.core.ProfileImpl;
import jade.core.Runtime;
import jade.wrapper.AgentContainer;
import jade.wrapper.ControllerException;


/**
 * SMAMainContainer
 */
public class SMAMainContainer {

    public static void main(String[] args) {

    	Runtime runtime = Runtime.instance();
    	ProfileImpl profile = new ProfileImpl();
    	profile.setParameter(ProfileImpl.GUI, "true");
    	AgentContainer mainContainer = runtime.createMainContainer(profile);
        AID client = new AID("consumer", AID.ISLOCALNAME);
        System.out.println("AID client = " + client);
        System.out.println("AID client.getLocalName() = " + client.getLocalName());
        try {
            mainContainer.start();
        } catch (ControllerException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    	
    }
}
