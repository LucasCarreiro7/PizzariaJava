package PizzariaSolid;

import java.util.Scanner;

public class Menu {
    Scanner scanner = new Scanner(System.in);
    Cliente cliente;
    GerenciadorCliente gerenciadorCliente = new GerenciadorCliente();

    public void telaInicial() {
        System.out.println("[1] - CADASTRAR NOVA CONTA");
        System.out.println("[2] - SAIR");
        int escolhaTelaPrincipal = scanner.nextInt();
        switch (escolhaTelaPrincipal) {
            case 1:
                gerenciadorCliente.cadastrarCliente();
                telaPrincipal();
                break;
            
            case 2:
                return;

            default:
                System.out.println("INSIRA UMA ESCOLHA VÁLIDA");
                break;
        }
    }

    public void telaPrincipal() {
        System.out.println("[1] - EXIBIR CARDÁPIO");
        System.out.println("[2] - INFORMAÇÕES DA CONTA");
        System.out.println("[3] - SAIR");
        int escolha = scanner.nextInt();

        switch (escolha) {
            case 1:
                Pedido pedido = new Pedido();
                pedido.escolherPizzas();
                break;
            case 2:
                gerenciadorCliente.informaçõesCliente();
                System.out.println("[0] - VOLTAR");
                if (scanner.nextInt() == 0) {
                    telaPrincipal();
                }
                break;
            case 3:
                return;

        }
    }
}
