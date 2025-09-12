package org.example;

import java.util.ArrayList;
import java.util.List;

public class Banco {
    private List<Conta> contas;

    public Banco() {
        this.contas = new ArrayList<>();
    }

    public void adicionarConta(Conta conta) {
        this.contas.add(conta);
    }

    private Conta buscarConta(int numero) {
        for (Conta conta : contas) {
            if (conta.getNumeroConta() == numero) {
                return conta;
            }
        }
        return null;
    }

    public void transferencia(int contaDe, int contaPara, double valor) throws CNEException, SIException {
        Conta origem = buscarConta(contaDe);
        if (origem == null) {
            throw new CNEException("Conta de origem não existe: " + contaDe);
        }

        Conta destino = buscarConta(contaPara);
        if (destino == null) {
            throw new CNEException("Conta de destino não existe: " + contaPara);
        }

        origem.debita(valor);
        destino.credita(valor);

        System.out.printf("Transferência de R$ %.2f da conta %d para %d realizada com sucesso.\n", valor, contaDe, contaPara);
    }

    public void balanco() {
        double totalDepositado = 0;
        double totalLimitesExcedidos = 0;

        System.out.println("\nRelatório de Balanço do Banco");
        for (Conta conta : contas) {
            System.out.println(conta);
            if (conta.getSaldo() > 0) {
                totalDepositado += conta.getSaldo();
            }
            if (conta.getSaldo() < 0) {
                //saldo negativo significa que o limite foi usado
                totalLimitesExcedidos += Math.abs(conta.getSaldo());
            }
        }
        System.out.println("-------------------------------------");
        System.out.printf("Total depositado (saldo positivo): R$ %.2f\n", totalDepositado);
        System.out.printf("Total de limites excedidos (cheque especial): R$ %.2f\n", totalLimitesExcedidos);
        System.out.println("-------------------------------------\n");
    }
}