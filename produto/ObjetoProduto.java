package encapsulamento.produto;

public class ObjetoProduto extends Produto {

	public static void main(String[] args) {

		ObjetoProduto Produto = new ObjetoProduto();

		Produto.setNome("Garrafa");
		Produto.setValor(59.90);

		System.out.println("Informações sobre o produto: ");
		Produto.exibirInformacoes();
		System.out.println("Testando dados inválidos:");

	}

}
