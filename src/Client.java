import java.util.Iterator;
import java.util.Vector;

public class Client {
    //attribut
    private String CodeClient;
    private  String NomClient;
    private String AdrClient;
    private String TelClient;
    //ListCommandes
    Vector<Commande> Listecommandes = new Vector<Commande>();
    //constructeur
    public Client(String CodeClient , String NomClient , String AdrClient, String TelClient){
        this.CodeClient = CodeClient;
        this.NomClient = NomClient;
        this.AdrClient = AdrClient;
        this.TelClient = TelClient;
        this.Listecommandes = new Vector<>();
    }
    //getters
    public String getCodeClient(){return CodeClient;}
    public String getNomClient(){return NomClient;}
    public String getAdrClient(){return AdrClient;}
    public String getTelClient(){return TelClient;}
    public Vector<Commande> getListcommandes (){return Listecommandes;}
    //setter
    public void setCodeClient(String CodeClient){this.CodeClient = CodeClient;}
    public void setNomClient(String NomClient){this.NomClient = NomClient;}
    //EnregistrerCommande
    public Boolean EnregistrerCommande(Commande cmd){
        if(cmd == null)return false;
        if(Listecommandes.contains(cmd))return false;
        Listecommandes.add(cmd);
        return true;
    }
    //Supprimer par Position
    public Boolean Supprimer(int Position){
        if(Position < 0 || Listecommandes.size() <= Position)return false;
        Listecommandes.remove(Position);
        return true;
    }
    //supprimer par Num commande better not use this 
    public Boolean Supprimeer(int numCommande){
        for(Commande c : Listecommandes){
            if(c.getNumCommande() == numCommande){
                Listecommandes.remove(c);
                return true;
            }
        }
        return false;
    }
    //suppriemr par NumCommande betetr use this "Iterator"
    Iterator<Commande> it = Listecommandes.iterator();
    public boolean supprimer(int NumCommande){
        while(it.hasNext()){
            Commande c = it.next();
            if(c.getNumCommande()==NumCommande){
                it.remove();
                return true;
            }
        }
        return false;
    }
    //Tostring
    @Override
    public String toString() {
        String results = "Client\n" +
                          "Code Client:" + this.CodeClient + "\n" +
                          "Nom Client:" + this.NomClient + "\n" +
                          "Adresse Client:" + this.AdrClient + "\n" +
                          "Telephone Client:" + this.TelClient + "\n" ;
        
        if(Listecommandes.isEmpty()){
            results += "aucun Commande trouve!";
        }else{
            for(Commande c : Listecommandes){
                results += c.toString() + "\n";
            }
        }
        return results;
    }

}

