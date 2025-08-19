package PizzariaSolid;

public class Cardapio {
    protected Pizza pizzas[];
    protected Bebidas bebidas[];

    public Cardapio() {
        pizzas = new Pizza[16];
        bebidas = new Bebidas[6];
        
        pizzas[0] = new Pizza("Margherita", "Molho de tomate, mussarela, tomate em rodelas, manjericão fresco", 52.90);
        pizzas[1] = new Pizza("Calabresa", "Molho de tomate, mussarela, calabresa fatiada, cebola", 54.90);
        pizzas[2] = new Pizza("Portuguesa", "Molho de tomate, mussarela, presunto, ovo, cebola, azeitona", 57.90);
        pizzas[3] = new Pizza("Quatro Queijos", "Molho de tomate, mussarela, provolone, gorgonzola, parmesão", 59.90);
        pizzas[4] = new Pizza("Frango com Catupiry", "Molho de tomate, mussarela, frango desfiado, catupiry", 56.90);
        pizzas[5] = new Pizza("Napolitana", "Molho de tomate, mussarela, tomate, parmesão, orégano", 53.90);
        pizzas[6] = new Pizza("Pepperoni", "Molho de tomate, mussarela, pepperoni", 58.90);
        pizzas[7] = new Pizza("Bacon e Cheddar", "Molho de tomate, mussarela, bacon crocante, cheddar", 59.90);
        pizzas[8] = new Pizza("Mediterrânea", "Molho de tomate, mussarela, alcachofra, azeitona preta, pimentão assado", 67.90);
        pizzas[9] = new Pizza("Trufa Negra", "Creme de queijo, cogumelos frescos, azeite de trufas negras", 78.90);
        pizzas[10] = new Pizza("Parma e Rúcula", "Molho de tomate italiano, mussarela, presunto de Parma, rúcula fresca", 74.90);
        pizzas[11] = new Pizza("Brie com Damasco", "Creme de queijo brie, damascos caramelizados, toque de mel", 72.90);
        pizzas[12] = new Pizza("Gorgonzola e Nozes", "Molho branco, gorgonzola, nozes caramelizadas, mel", 71.90);
        pizzas[13] = new Pizza("Camarão ao Alho e Óleo", "Creme branco, mussarela, camarão salteado no alho, toque de limão siciliano", 75.90);
        pizzas[14] = new Pizza("Doce de Chocolate", "Creme de chocolate, morango ou banana, leite condensado", 51.90);
        pizzas[15] = new Pizza("Chocolate Belga com Morango", "Chocolate belga derretido, morangos frescos, raspas de chocolate", 64.90);
        
        bebidas[0] = new Bebidas("Água Mineral Sem Gás 500ml", 4.90);
        bebidas[1] = new Bebidas("Água Mineral Com Gás 500ml", 5.90);
        bebidas[2] = new Bebidas("Refrigerante Lata 350ml", 6.90);
        bebidas[3] = new Bebidas("Refrigerante 600ml", 8.90);
        bebidas[4] = new Bebidas("Suco Natural de Laranja 300ml", 9.90);
        bebidas[5] = new Bebidas("Suco Natural de Uva 300ml", 10.90);
    }

    public void exibirCardapio() {
        System.out.println("\nPIZZAS: ");
        for (int i=0; i<pizzas.length; i++) {
            System.out.println("[" + (i+1) + "] - " + pizzas[i].getNome() + " - " + pizzas[i].getDescricao() + " - " + pizzas[i].getPreco());
        }
        System.out.println("\nBEBIDAS: ");
        for (int i=0; i<bebidas.length; i++) {
            System.out.println("[" + (i+17) + "] - " + bebidas[i].getNome() + " - " + bebidas[i].getPreco());
        }
        
    }

}

