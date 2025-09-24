package encapsulamento.produto;

public class Produto {

	private String nome;
	private double valor;
	private String exibirInformacoes;

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		if (nome != null && !nome.isEmpty()) {
			this.nome = nome;
		} else {
			System.out.println("Nome inválido. O nome não pode estar vazio.");
		}
	}

	public double getValor() {
		return valor;
	}

	public void setValor(double valor) {
		if (valor >= 0) {
			this.valor= valor;
		} else {
			System.out.println("Preço inválido. O preço não pode ser negativo.");
		}
	}

	public void exibirInformacoes() {
		System.out.println("Produto: " + nome);
		System.out.println("Preço: R$ " + valor);
	}

}
