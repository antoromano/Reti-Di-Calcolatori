import java.io.*;
public class Oggetto implements Serializable{
    private int matricola;
    private String nome;
    public Oggetto(int m,String n){
        this.nome=n;this.matricola=m;
    }
    public int getMatricola(){
        return this.matricola;}
    public String getNome(){
        return this.nome;}
}
