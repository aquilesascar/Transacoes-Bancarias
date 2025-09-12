package org.example;

public class TestaBanco {
    public static void main(String[] args) {
        Banco meuBanco = new Banco();

        //contas
        meuBanco.adicionarConta(new Conta(101, 500.0, false, 0)); // Conta comum
        meuBanco.adicionarConta(new Conta(202, 1000.0, true, 500.0)); // Conta especial
        meuBanco.adicionarConta(new Conta(303, 200.0, true, 100.0)); // Conta especial com pouco saldo

        meuBanco.balanco();

        //10 Transferências
        realizarTransferencia(meuBanco, 1, 202, 101, 200.0); // Válida
        realizarTransferencia(meuBanco, 2, 101, 202, 600.0); // Inválida: Saldo insuficiente na conta comum
        realizarTransferencia(meuBanco, 3, 202, 101, 1200.0); // Válida: Usando o limite da conta especial
        realizarTransferencia(meuBanco, 4, 303, 101, 350.0); // Inválida: Saldo + limite insuficientes
        realizarTransferencia(meuBanco, 5, 101, 999, 50.0); // Inválida: Conta de destino não existe
        realizarTransferencia(meuBanco, 6, 888, 202, 50.0); // Inválida: Conta de origem não existe
        realizarTransferencia(meuBanco, 7, 303, 101, 250.0); // Válida: Usando o limite
        realizarTransferencia(meuBanco, 8, 202, 303, 100.0); // Válida
        realizarTransferencia(meuBanco, 9, 101, 303, 10.0); // Válida
        realizarTransferencia(meuBanco, 10, 202, 101, 400.0); // Inválida: Excede o limite restante

        meuBanco.balanco();
    }

    public static void realizarTransferencia(Banco banco, int numOp, int de, int para, double valor) {
        System.out.printf("Tentativa de Operação\n", numOp);
        try {
            banco.transferencia(de, para, valor);
        } catch (CNEException | SIException e) {
            System.err.println("Falha na transferência: " + e.getMessage());
        } finally {
            System.out.println("----------------------------------\n");
        }
    }
}