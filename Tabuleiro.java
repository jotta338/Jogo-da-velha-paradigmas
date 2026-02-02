package velha;

// CLASSE 1: Responsável pelo grid e lógica de verificação
class Tabuleiro {
    private char[][] mapa;

    public Tabuleiro() {
        mapa = new char[3][3];
        limparTabuleiro();
    }

    public void limparTabuleiro() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                mapa[i][j] = ' ';
            }
        }
    }

    public void imprimir() {
        System.out.println("-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(mapa[i][j] + " | ");
            }
            System.out.println();
            System.out.println("-------------");
        }
    }

    // Retorna verdadeiro se a jogada foi válida e realizada
    public boolean fazerJogada(int linha, int coluna, char simbolo) {
        if (linha >= 0 && linha < 3 && coluna >= 0 && coluna < 3 && mapa[linha][coluna] == ' ') {
            mapa[linha][coluna] = simbolo;
            return true;
        }
        return false;
    }

    public boolean verificarVencedor(char simbolo) {
        // Verificar linhas e colunas
        for (int i = 0; i < 3; i++) {
            if ((mapa[i][0] == simbolo && mapa[i][1] == simbolo && mapa[i][2] == simbolo) ||
                (mapa[0][i] == simbolo && mapa[1][i] == simbolo && mapa[2][i] == simbolo)) {
                return true;
            }
        }
        // Verificar diagonais
        if ((mapa[0][0] == simbolo && mapa[1][1] == simbolo && mapa[2][2] == simbolo) ||
            (mapa[0][2] == simbolo && mapa[1][1] == simbolo && mapa[2][0] == simbolo)) {
            return true;
        }
        return false;
    }

    public boolean estaCheio() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (mapa[i][j] == ' ') return false;
            }
        }
        return true;
    }
}