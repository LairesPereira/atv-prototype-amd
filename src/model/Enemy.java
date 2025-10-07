package model;

public class Enemy {
    public String name;
    public int vida;
    public int dano;
    public int velocidade;

    public Enemy(String name, int vida, int dano, int velocidade) {
        this.name = name;
        this.vida = vida;
        this.dano = dano;
        this.velocidade = velocidade;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public int getDano() {
        return dano;
    }

    public void setDano(int dano) {
        this.dano = dano;
    }

    public int getVelocidade() {
        return velocidade;
    }

    public void setVelocidade(int velocidade) {
        this.velocidade = velocidade;
    }

    public void exibirInfo() {
        System.out.println("Nome: " + this.name);
        System.out.println("Vida: " + this.vida);
        System.out.println("Dano: " + this.dano);
        System.out.println("Velocidade: " + this.velocidade);
    }
}
