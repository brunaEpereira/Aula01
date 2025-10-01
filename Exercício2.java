package Atividades;

public class Exercício2 {
	public class Produto {
	  
	    private String nome;
	    private double preco;

	    public Produto(String nome, double preco) {
	        setNome(nome);
	        setPreco(preco);
	    }

	    public String getNome() {
	        return nome;
	    }

	    public void setNome(String nome) {
	        if (nome != null && !nome.isEmpty()) {
	            this.nome = nome;
	        } else {
	            System.out.println("Nome inválido. Atribuindo nome padrão.");
	            this.nome = "Sem nome";
	        }
	    }

	    public double getPreco() {
	        return preco;
	    }

	    public void setPreco(double preco) {
	        if (preco >= 0) {
	            this.preco = preco;
	        } else {
	            System.out.println("Preço inválido. Atribuindo R$0.0");
	            this.preco = 0.0;
	        }
	    }

	    public void exibirInformacoes() {
	        System.out.println("Nome do produto: " + nome);
	        System.out.println("Preço: R$" + preco);
	    }
	}


}
