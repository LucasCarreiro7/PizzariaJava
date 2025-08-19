package PizzariaSolid;

import java.util.Scanner;

public class Pedido {
    protected double valorTotal;
    Pizza pizzasEscolhidas[];
    Bebidas bebidasEscolhidas[];
    Scanner scanner = new Scanner(System.in);
    int contadorPizzasEscolhidas = 0;
    int contadorBebidasEscolhidas = 0;
    
    public Pedido() {
        this.valorTotal = 0;
        pizzasEscolhidas = new Pizza[50];
        bebidasEscolhidas = new Bebidas[50];
    }

    public void escolherPizzas() {
        Cardapio cardapio = new Cardapio();
        cardapio.exibirCardapio();

        System.out.println("\nPARA ESCOLHER UM ITEM DIGITE O NÚMERO DE IDENTIFIÇÃO CORRESPONDENTE");
        System.out.println("PARA IR PARA O CARRINHO DIGITE 0");

        int escolha = 1;

        while (escolha != 0) {
            escolha = scanner.nextInt();

            if (escolha > 0 && escolha <= 16) {
                int indice = escolha - 1;
                pizzasEscolhidas[contadorPizzasEscolhidas] = cardapio.pizzas[indice];
                contadorPizzasEscolhidas++;
                
                valorTotal += cardapio.pizzas[indice].getPreco();
                System.out.println("PIZZA ESCOLHIDA: " + cardapio.pizzas[indice].getNome());
                System.out.println("VALOR DA PIZZA: R$ " + cardapio.pizzas[indice].getPreco());
                System.out.println("VALOR NO CARRINHO: R$ " + valorTotal);
                
            }
            else if (escolha >= 17 && escolha <= 22) { 
            int indice = escolha - 17;
            bebidasEscolhidas[contadorBebidasEscolhidas] = cardapio.bebidas[indice];
            contadorBebidasEscolhidas++;

            valorTotal += cardapio.bebidas[indice].getPreco();
            System.out.println("BEBIDA ESCOLHIDA: " + cardapio.bebidas[indice].getNome());
            System.out.println("VALOR DA BEBIDA: R$ " + cardapio.bebidas[indice].getPreco());
            System.out.println("VALOR NO CARRINHO: R$ " + valorTotal);
            }
            else if (escolha != 0) {
            System.out.println("Opção inválida! Tente novamente.");
            }
        }
        finalizarPedido();

    }

    protected void finalizarPedido() {
        System.out.println("\nDETALHES DO PEDIDO:");
        System.out.println("PIZZAS ESCOLHIDAS:");
            for (int i = 0; i < contadorPizzasEscolhidas; i++) {
                System.out.println("- " + pizzasEscolhidas[i].getNome());
            }
        
        System.out.println("\nBEBIDAS ESCOLHIDAS:");
            for (int i = 0; i < contadorBebidasEscolhidas; i++) {
                System.out.println("- " + bebidasEscolhidas[i].getNome());
        }
        System.out.print("\nVALOR TOTAL DA COMPRA: R$ " + valorTotal);
        return;
    }



}
