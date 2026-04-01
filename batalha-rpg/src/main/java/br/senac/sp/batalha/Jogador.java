package br.senac.sp.batalha;

import java.util.Random;

public class Jogador {

    private String nome;
    private int vida;
    private int vidaMaxima;
    private int ataque;
    private int defesa;

    private static final int VIDA_PADRAO = 100;

    // Construtor para jogador do usuário
    public Jogador(String nome, int ataque, int defesa) {
        this.nome = nome;
        this.vida = VIDA_PADRAO;
        this.vidaMaxima = VIDA_PADRAO;
        this.ataque = ataque;
        this.defesa = defesa;
    }

    // Construtor para inimigos
    public Jogador(String nome, int vida, int ataque, int defesa) {
        this.nome = nome;
        this.vida = vida;
        this.vidaMaxima = vida; // MUITO IMPORTANTE
        this.ataque = ataque;
        this.defesa = defesa;
    }

    // Método de ataque
    public String atacar(Jogador inimigo) {
        Random random = new Random();

        // Cálculo de dano base
        int dano = (int) Math.round(this.ataque * (100.0 / (100 + inimigo.getDefesa())));
        if (dano < 1) dano = 1;

        // Chance de crítico (10%)
        boolean critico = random.nextInt(100) < 10;
        if (critico) {
            dano *= 2;
        }

        // Aplica dano
        inimigo.receberDano(dano);

        // Retorna mensagem
        if (critico) {
            return "ATAQUE CRITICO! " + this.nome + " atacou " + inimigo.getNome() + " e causou " + dano + " de dano";
        } else {
            return this.nome + " atacou " + inimigo.getNome() + " e causou " + dano + " de dano";
        }
    }

    // Receber dano
    public void receberDano(int dano) {
        this.vida -= dano;
        if (this.vida < 0) {
            this.vida = 0;
        }
    }

    // Porcentagem da vida (ESSENCIAL para a barra)
    public int getVidaPercentual() {
        return (int) ((vida * 100.0) / vidaMaxima);
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public int getVida() {
        return vida;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public int getAtaque() {
        return ataque;
    }

    public int getDefesa() {
        return defesa;
    }

    // Criar inimigo aleatório
    public static Jogador criarInimigoAleatorio() {
        String[] nomes = {"Abysscaller", "Soulbinder", "Voxanomaly", "Galefiend", "Gigglegore"};
        Random random = new Random();

        String nome = nomes[random.nextInt(nomes.length)];
        int vida = random.nextInt(21) + 80;      // 80 a 100
        int ataque = random.nextInt(15) + 15;    // 15 a 29
        int defesa = random.nextInt(10) + 5;     // 5 a 14

        return new Jogador(nome, vida, ataque, defesa);
    }
}