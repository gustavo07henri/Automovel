package org.example.classes;

public class Motocicleta extends Automovel{

    private int cilindrada;
    private String categoria;

    public Motocicleta(String marca, String modelo, int ano, int velocidadeAtual, String categoria, int cilindrada) {
        super(marca, modelo, ano, velocidadeAtual);
        this.categoria = categoria;
        this.cilindrada = cilindrada;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    @Override
    public void acelerar(int incremento) {
        int novaVelocidade = getVelocidadeAtual() + incremento * (1 + (cilindrada / 1000));
        this.setVelocidadeAtual(novaVelocidade);
    }

    @Override
    public void frear(int decremento) {
        int novaVelocidade = getVelocidadeAtual() - decremento * (1 + (cilindrada / 1000));
        this.setVelocidadeAtual(novaVelocidade);
    }

    public String empinar(){
        return "A moto está empinando. CHAPAAA!!!!!";
    }

    @Override
    public String toString() {
        return String.format("""
                %s
                Categoria: %s
                Cilindrada: %s
                """, super.toString(), this.categoria, this.cilindrada);
    }
}
