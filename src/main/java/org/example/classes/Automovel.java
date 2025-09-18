package org.example.classes;

public abstract class Automovel {
    private String marca;
    private String modelo;
    private int ano;
    private int velocidadeAtual;

    public Automovel(String marca, String modelo, int ano, int velocidadeAtual) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.velocidadeAtual = velocidadeAtual;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public int getVelocidadeAtual() {
        return velocidadeAtual;
    }

    public void setVelocidadeAtual(int velocidadeAtual) {
        this.velocidadeAtual = velocidadeAtual;
    }

    public void acelerar(int incremento){}
    public void frear(int decremento){}

    @Override
    public String toString() {
        return String.format("""
                Marca: %s
                Modelo: %s 
                Ano: %d
                Velocidade Atual: %d
                """, this.marca, this.modelo, this.ano, this.velocidadeAtual);
    }
}
