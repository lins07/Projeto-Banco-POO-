public class Main {
    public static void main(String[] args) {
        System.out.println("Bem-vindo ao Banco Digital!");
        Client client1 = new Client();
        client1.setNome("Marcos Lins");

        ContaCorrente cc = new ContaCorrente(client1);
        ContaPoupaca Poupanca = new ContaPoupaca(client1);

        cc.depositar(50);
        cc.transferir(200, Poupanca);

        cc.imprimirExtrato();
        Poupanca.imprimirExtrato();

    }

}
