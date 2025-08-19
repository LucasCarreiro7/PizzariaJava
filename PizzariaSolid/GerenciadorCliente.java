package PizzariaSolid;

import java.util.Scanner;

public class GerenciadorCliente {
    Cliente cliente = new Cliente();
    Scanner scanner = new Scanner(System.in);

    public void cadastrarCliente() {
        System.out.println("BEM-VINDO, INSIRA SUAS INFORMAÇÕES PARA PROSSEGUIR");

        System.out.print("NOME DE USUÁRIO: ");
        cliente.setNome(scanner.nextLine());
        System.out.print("TELEFONE: ");
        cliente.setTelefone(scanner.nextLine());
        System.out.print("ENDEREÇO: ");
        cliente.setEndereco(scanner.nextLine());
        System.out.print("E-MAIL: ");
        cliente.setEmail(scanner.nextLine());
        System.out.print("SENHA: ");
        cliente.setSenha(scanner.nextLine());

        System.out.println("\nSEJA BEM VINDO, " + cliente.getNome().toUpperCase());
    }

    protected void informaçõesCliente() {
        System.out.println("\nINFORMAÇÕES DA CONTA");
        System.out.println("NOME: " + cliente.getNome());
        System.out.println("TELEFONE: " + cliente.getTelefone());
        System.out.println("ENDEREÇO: " + cliente.getEndereco());
        System.out.println("EMAIL: " + cliente.getEmail());
    }

}
