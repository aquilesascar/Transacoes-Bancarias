package org.example;

public class Conta {
    private int numeroConta;
    private double saldo;
    private boolean clienteEspecial;
    private double limite; //limite do cheque especial para clientes especiais

    public Conta(int numeroConta, double saldoInicial, boolean clienteEspecial, double limite) {
        this.numeroConta = numeroConta;
        this.saldo = saldoInicial;
        this.clienteEspecial = clienteEspecial;
        //o limite só é válido se o cliente for especial
        this.limite = clienteEspecial ? limite : 0;
    }

    public void debita(double valor) throws SIException {
        double saldoDisponivel = this.saldo;
        if (this.clienteEspecial) {
            saldoDisponivel += this.limite;
        }

        if (valor > saldoDisponivel) {
            throw new SIException(
                    String.format("Saldo insuficiente na conta %d. Saldo disponível (com limite): %.2f, Tentativa de débito: %.2f",
                            this.numeroConta, saldoDisponivel, valor)
            );
        }
        this.saldo -= valor;
    }

    public void credita(double valor) {
        if (valor > 0) {
            this.saldo += valor;
        }
    }

    // Getters para acesso aos dados
    public int getNumeroConta() {
        return numeroConta;
    }

    public double getSaldo() {
        return saldo;
    }

    @Override
    public String toString() {
        return String.format("Conta: %d, Saldo: R$ %.2f, Especial: %b, Limite: R$ %.2f",
                numeroConta, saldo, clienteEspecial, limite);
    }
}