public class ContaPoupaca extends Conta {

    public ContaPoupaca(Client client) {
        super(client);
    }

    @Override
    public void imprimirExtrato() {
        System.out.println("=== Extrato Conta Poupança ===");
        imprimirInfosComuns();
    }

}
