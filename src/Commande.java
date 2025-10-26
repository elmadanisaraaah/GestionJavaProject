import java.util.*;

public class Commande implements Comparable<Commande>{                                
    //Attribut
    private int Numcommande;
    private Date DateCommande;
    private String NomFournisseur;
    //Constructeur
    public Commande(int Numcommande ,Date DateCommande , String NomFournisseur){
        this.Numcommande = Numcommande;
        this.DateCommande = DateCommande;
        this.NomFournisseur = NomFournisseur;

    }
    //getter
    public int getNumCommande(){return Numcommande;}
    public Date getDateCommande(){return DateCommande;}
    public String getNomFournisseur(){return NomFournisseur;}
    //setter
    public void setNumCommande(int Numcommande){this.Numcommande = Numcommande;}
    public void setDateCommande(Date DateCommande){this.DateCommande = DateCommande;}
    public void setNomFournisseur(String NomFournisseur){this.NomFournisseur = NomFournisseur;}
    //toString()
    public String toString(){
        return "Commande: NumCommande = " + this.Numcommande + ", Date Commande = " + this.DateCommande + ", Nom fournisseur = " + this.NomFournisseur;
    }
    //equals
    public boolean equals(Object obj){
        if(this==obj)return true;
        if(obj == null || getClass() != obj.getClass()){return false;}
        Commande other = (Commande)obj; 
        return this.Numcommande == other.Numcommande;
    }
    @Override
    public int compareTo(Commande  Cmd){
        return this.DateCommande.compareTo(Cmd.DateCommande);
    }

}
