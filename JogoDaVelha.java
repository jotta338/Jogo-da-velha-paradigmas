package velha;

import java.util.Scanner;

public class JogoDaVelha {
    private Tabuleiro tabuleiro;
    private Jogador jogador1;
    private Jogador jogador2;
    private Jogador jogadorAtual;
    private Scanner scanner;

    public JogoDaVelha() {
        tabuleiro = new Tabuleiro();
        scanner = new Scanner(System.in);
        jogador1 = new Jogador("Jogador 1", 'X');
        jogador2 = new Jogador("Jogador 2", 'O');
        jogadorAtual = jogador1;
    }

    public void iniciar() {
        boolean jogoAtivo = true;

        System.out.println("Bem-vindo ao Jogo da Velha (POO)!");
        
        while (jogoAtivo) {
            tabuleiro.imprimir();
            System.out.println("Vez de: " + jogadorAtual.getNome() + " (" + jogadorAtual.getSimbolo() + ")");
            realizarJogada();

            if (tabuleiro.verificarVencedor(jogadorAtual.getSimbolo())) {
                tabuleiro.imprimir();
                System.out.println("Parabéns! " + jogadorAtual.getNome() + " venceu!");
                jogoAtivo = false;
            } else if (tabuleiro.estaCheio()) {
                tabuleiro.imprimir();
                System.out.println("O jogo empatou (Velha)!");
                jogoAtivo = false;
            } else {
                trocarJogador();
            }
        }
        scanner.close();
    }

    private void realizarJogada() {
        boolean jogadaValida = false;
        while (!jogadaValida) {
            System.out.print("Digite a linha (1-3) e coluna (1-3): ");
            try {
                int linha = scanner.nextInt() - 1; // Ajuste para índice 0
                int coluna = scanner.nextInt() - 1;

                if (tabuleiro.fazerJogada(linha, coluna, jogadorAtual.getSimbolo())) {
                    jogadaValida = true;
                } else {
                    System.out.println("Posição inválida ou ocupada! Tente novamente.");
                }
            } catch (Exception e) {
                System.out.println("Entrada inválida. Use números inteiros.");
                scanner.next(); // Limpar buffer
            }
        }
    }

    private void trocarJogador() {
        jogadorAtual = (jogadorAtual == jogador1) ? jogador2 : jogador1;
    }

    public static void main(String[] args) {
        JogoDaVelha jogo = new JogoDaVelha();
        jogo.iniciar();
    }
}