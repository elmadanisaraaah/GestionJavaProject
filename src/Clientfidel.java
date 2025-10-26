public class Clientfidel extends Client{
    //Attribut
    private String CodeFidelite;
    private float TauxReduction;
    //constructeur
    public Clientfidel(String CodeClient , String NomClient , String AdrClient, String TelClient,String CodeFidelite , float TauxReduction){
        super(CodeClient, NomClient, AdrClient, TelClient);
        this.CodeFidelite = CodeFidelite;
        this.TauxReduction = TauxReduction;
    }
    //Getters
    public String getCodeFidelite(){return CodeFidelite;}
    public float getTauxReduction(){return TauxReduction;}
    //setters
    public void setCodeFidelite(String CodeFidelite){this.CodeFidelite = CodeFidelite;}
    public void setTauxReduction (Float TauxReduction){this.TauxReduction = TauxReduction;}
    //toString()
    @Override
    public String toString(){
        return super.toString() + "CodeFidelite:" + this.CodeFidelite + "\n" + "TauxReduction: " + this.TauxReduction;
    }
}
