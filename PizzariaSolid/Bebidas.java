package PizzariaSolid;

public class Bebidas {
    private String nome;
    private double preco;

    
    public Bebidas(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }
    public void setPreco(double preco) {
        this.preco = preco;
    }

    
    @Override
    public String toString() {
        return "Nome: " + nome + "\nPreco: " + preco;
    }

}
