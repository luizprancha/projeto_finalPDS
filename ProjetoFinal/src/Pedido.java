// Pedido.java
import java.util.ArrayList;
import java.util.List;

public class Pedido {
    // Campos que definem um único pedido
    private int numeroLanche;
    private String nomeLanche;

    private boolean alface;
    private boolean tomate;
    private boolean ervilha;
    private boolean picles;
    private boolean milho;

    private String quantidadeCarne;
    private String queijo;

    // Construtor
    public Pedido(int numeroLanche, String nomeLanche) {
        this.numeroLanche = numeroLanche;
        this.nomeLanche = nomeLanche;
        // Valores padrão para evitar null
        this.quantidadeCarne = "1 Carne";
        this.queijo = "Sem queijo";
    }

    // Método para formatar as modificações (usado na Tela04)
    public List<String> getModificacoesFormatadas() {
        List<String> lista = new ArrayList<>();
        if (alface) lista.add("Alface");
        if (tomate) lista.add("Tomate");
        if (ervilha) lista.add("Ervilha");
        if (picles) lista.add("Picles");
        if (milho) lista.add("Milho");

        // Customizações que sempre têm um valor
        lista.add("Carnes: " + quantidadeCarne);
        lista.add("Queijo: " + queijo);
        
        return lista;
    }

    // GETTERS E SETTERS (necessários para as Telas 02, 03 e 04)
    public int getNumeroLanche() { return numeroLanche; }
    public String getNomeLanche() { return nomeLanche; }
    public void setAlface(boolean alface) { this.alface = alface; }
    public void setTomate(boolean tomate) { this.tomate = tomate; }
    public void setErvilha(boolean ervilha) { this.ervilha = ervilha; }
    public void setPicles(boolean picles) { this.picles = picles; }
    public void setMilho(boolean milho) { this.milho = milho; }
    public void setQuantidadeCarne(String quantidadeCarne) { this.quantidadeCarne = quantidadeCarne; }
    public void setQueijo(String queijo) { this.queijo = queijo; }
    
    // Getters auxiliares para popular a Tela03
    public boolean isAlface() { return alface; }
    public boolean isTomate() { return tomate; }
    public boolean isErvilha() { return ervilha; }
    public boolean isPicles() { return picles; }
    public boolean isMilho() { return milho; }
    public boolean isComQueijo() { return queijo.equals("Com queijo"); }
    public String getQuantidadeCarneRaw() { return quantidadeCarne; }
}