// package agent;
//
// import jade.core.AID;
// import jade.core.Agent;
// import jade.domain.DFService;
// import jade.domain.FIPAException;
// import jade.domain.FIPAAgentManagement.DFAgentDescription;
// import jade.domain.FIPAAgentManagement.ServiceDescription;
//
// /**
//  * BookBuyerAgent
//  */
// public class BookBuyerAgent extends Agent {
//
//     private String targetBookTitle;
//     private AID[] sellerAgents = { new AID("seller1", AID.ISLOCALNAME), new AID("seller2", AID.ISLOCALNAME) };
//
//     protected void setup() {
//
//         // welcome message
//         System.out.println("Hello! Buyer-agent " + getAID() + " is ready.");
//
//         // Get the title of the book to buy as a start-up argument
//         Object[] args = getArguments();
//         if (args != null && args.length > 0) {
//             targetBookTitle = (String) args[0];
//             System.out.println("Trying to buy " + targetBookTitle);
//         } else {
//             // Make the agent terminate immediatly
//             System.out.println("No book title specified");
//             doDelete();
//         }
//
//         // Register the book-selling service in the yellow pages
//         DFAgentDescription dfd = new DFAgentDescription();
//         dfd.setName(getAID());
//         ServiceDescription sd = new ServiceDescription();
//         sd.setType("book-selling");
//         sd.setName("JADE-book-trading");
//         dfd.addServices(sd);
//         try {
//             DFService.register(this, dfd);
//         } catch (FIPAException fe) {
//             fe.printStackTrace();
//         }
//
//         addBehaviour(new TickerBehaviour(this, 6000) {
//             protected void onTick() {
//                 // Update the list of seller agents
//                 DFAgentDescription template = new DFAgentDescription();
//                 ServiceDescription sd = new ServiceDescription();
//                 sd.setType("book-selling");
//                 template.addServices(sd);
//                 try {
//                     DFAgentDescription[] result = DFService.search(myAgent, template);
//                 }
//             }
//         });
//     }
//
//     @Override
//     protected void takeDown() {
//         // Deregistrer from the yellow pages
//         try {
//             DFService.deregister(this);
//         } catch (FIPAException fe) {
//             fe.printStackTrace();
//         }
//     }
// }
