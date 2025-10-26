import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
public class Main
{
     private static Date parseDate(String s) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd").parse(s);
        } catch (ParseException e) {
            // fallback: date actuelle si parsing échoue
            return new Date();
        }
    }
    public static void main(String[] args){
        //Initialiser les commandes
        Commande cmd1 = new Commande(1, parseDate("2025-03-01"), "FournisseurA");
        Commande cmd2 = new Commande(2, parseDate("2025-02-20"), "FournisseurB");
        Commande cmd3 = new Commande(3, parseDate("2025-03-10"), "FournisseurC");
        Commande cmdD = new Commande(2, parseDate("2025-02-20"), "FournisseurB");

        //initialiser les Client
        Client client1 = new Client("C001", "Sarah Elmadani", "Casablanca", "0612345678");
        Client client2 = new Client("C002", "Hiba", "Rabat", "0698765432");
        Clientfidel client3 = new Clientfidel("C003", "Amina", "Kénitra", "0666666666", "F-2025", 12.5f);

        //ajouter les commandes aux client 
        client1.EnregistrerCommande(cmd1);
        client1.EnregistrerCommande(cmd2);
        client1.EnregistrerCommande(cmd3);
        client1.EnregistrerCommande(cmd2);

        client2.EnregistrerCommande(cmd2);

        client3.EnregistrerCommande(cmd1);
        client3.EnregistrerCommande(cmdD);

        //list de Client
        List<Client> Clients = new ArrayList<>();
        Clients.add(client1);
        Clients.add(client2);
        Clients.add(client3);

        //afficher list de commande de client 1
        System.out.println("=== Avant tri des commandes du client 1 ===");
        System.out.println(client1);

        Collections.sort(client1.getListcommandes());

        System.out.println("=== Après tri des commandes du client 1 ===");
	    System.out.println(client1);

        //Set
        Set<Commande> Commandeunique = new HashSet<>(client1.getListcommandes());
	    System.out.println("Commandes uniques de " + client1.getNomClient() + " : " + Commandeunique);

        //Map
        Map<String, Client> clientMap = new HashMap<>();
        clientMap.put(client1.getCodeClient(), client1);
        clientMap.put(client2.getCodeClient(), client2);
        clientMap.put(client3.getCodeClient(), client3);

        System.out.println("=== Map des clients ===");
        for (Map.Entry<String, Client> entry : clientMap.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue().getNomClient());
        }
    }
}