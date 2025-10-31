package backend;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Produto {

	// Caminhos dos arquivos de produtos e temporário
	private String caminho = "C:\\Users\\mattc\\Documents\\Step\\Java SE\\workspace_final\\FinalProject\\src\\files\\produtos.txt";
	private String tempCaminho = "C:\\Users\\mattc\\Documents\\Step\\Java SE\\workspace_final\\FinalProject\\src\\files\\temp_produtos.txt";

	// Atributos do produto
	private String codigo;
	private String nome;
	private String categoria;
	private double preco;
	private int quantidadeEstoque;

	// ==================== GETTERS E SETTERS ==================== //

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	public double getPreco() {
		return preco;
	}

	public void setPreco(double preco) {
		this.preco = preco;
	}

	public int getQuantidadeEstoque() {
		return quantidadeEstoque;
	}

	public void setQuantidadeEstoque(int quantidadeEstoque) {
		this.quantidadeEstoque = quantidadeEstoque;
	}

	// ==================== CONSTRUTORES ==================== //

	public Produto() {
		super(); // Chama o construtor da classe pai (Object)
	}

	public Produto(String codigo, String nome, String categoria, double preco, int quantidadeEstoque) {
		super();
		this.codigo = codigo;
		this.nome = nome;
		this.categoria = categoria;
		this.preco = preco;
		this.quantidadeEstoque = quantidadeEstoque;
	}

	// ==================== MÉTODOS ==================== //

	// Método para cadastrar um produto
	public boolean cadastrar() {
		try {
			// Primeiro valida todos os campos do produto
			if (validarNome(nome) && validarCategoria(categoria) && validarCodigo(codigo) && validarPreco(preco)
					&& validarQuantidade(quantidadeEstoque)) {

				// Abre o arquivo para adicionar no final (append = true)
				FileWriter fw = new FileWriter(caminho, true);
				BufferedWriter bw = new BufferedWriter(fw);

				// Escreve os dados no formato "nome # codigo # categoria # preco # quantidade"
				bw.write(nome + " # " + codigo + " # " + categoria + " # " + preco + " # " + quantidadeEstoque);
				bw.newLine(); // Quebra de linha

				// Fecha os streams
				bw.close();
				fw.close();
				return true; // Cadastro bem-sucedido
			} else {
				return false; // Dados inválidos
			}
		} catch (IOException e) {
			System.out.println("Erro ao escrever no arquivo: " + e.getMessage());
			return false; // Erro na escrita
		}
	}

	// ==================== VALIDAÇÕES ==================== //

	// Valida nome do produto
	public boolean validarNome(String nome) {
		if (nome == null || nome.trim().isEmpty()) // Checa nulo ou vazio
			return false;
		nome = nome.trim(); // Remove espaços extras
		if (nome.length() < 3) // Nome mínimo de 3 caracteres
			return false;

		// Verifica se contém apenas letras e espaços
		for (int i = 0; i < nome.length(); i++) {
			char c = nome.charAt(i);
			if (!Character.isLetter(c) && c != ' ')
				return false;
		}
		return true;
	}

	// Valida código do produto
	public boolean validarCodigo(String codigo) {
		if (codigo == null || codigo.trim().isEmpty())
			return false;
		codigo = codigo.trim();
		if (codigo.length() < 3)
			return false;

		// Aceita letras, números, hífen e underline
		for (int i = 0; i < codigo.length(); i++) {
			char c = codigo.charAt(i);
			if (!Character.isLetterOrDigit(c) && c != '-' && c != '_')
				return false;
		}
		return true;
	}

	// Valida categoria
	public boolean validarCategoria(String categoria) {
		if (categoria == null || categoria.trim().isEmpty())
			return false;
		categoria = categoria.trim();
		if (categoria.length() < 3)
			return false;

		// Só letras e espaços
		for (int i = 0; i < categoria.length(); i++) {
			char c = categoria.charAt(i);
			if (!Character.isLetter(c) && c != ' ')
				return false;
		}
		return true;
	}

	// Valida preço
	public boolean validarPreco(double preco) {
		return preco > 0; // Preço deve ser positivo
	}

	// Valida quantidade
	public boolean validarQuantidade(int quantidade) {
		return quantidade >= 0; // Quantidade não pode ser negativa
	}

	// ==================== LOCALIZAÇÃO ==================== //

	// Localiza produto pelo código
	public boolean localizarPorCodigo(String codigoProcurado) {
		if (codigoProcurado == null || codigoProcurado.isEmpty()) {
			System.out.println("Código inválido!");
			return false;
		}

		boolean isLocal = false;

		try {
			FileReader fr = new FileReader(caminho);
			BufferedReader br = new BufferedReader(fr);
			String linha;

			// Lê cada linha do arquivo
			while ((linha = br.readLine()) != null) {
				String[] dados = linha.split(" # "); // Divide os campos
				if (dados.length >= 5) { // Garantir que tem todos os campos
					String codigoLinha = dados[1];
					if (codigoLinha.equals(codigoProcurado)) { // Se encontrou
						isLocal = true;
						mostrarDadosProduto(dados); // Mostra os dados
						break;
					}
				}
			}

			if (!isLocal) {
				System.out.println("Nenhum produto encontrado com o código: " + codigoProcurado);
			}

			br.close();
			fr.close();
			return isLocal;

		} catch (IOException e) {
			System.out.println("Erro ao ler o arquivo: " + e.getMessage());
			return false;
		}
	}

	// Mostra os dados do produto
	public void mostrarDadosProduto(String[] dados) {
		if (dados.length < 5) { // Checa se os dados são válidos
			System.out.println("Dados incompletos para exibição!");
			return;
		}

		System.out.println("\nProduto encontrado!");
		System.out.println("-----------------------------");
		System.out.println("Nome: " + dados[0]);
		System.out.println("Código: " + dados[1]);
		System.out.println("Categoria: " + dados[2]);
		System.out.println("Preço: R$ " + dados[3]);
		System.out.println("Quantidade em Estoque: " + dados[4]);
	}

	// Verifica se o produto existe pelo código
	public boolean existeProduto(String codigoProcurado) {
		if (codigoProcurado == null || codigoProcurado.trim().isEmpty()) {
			return false;
		}

		boolean encontrado = false;

		try {
			BufferedReader br = new BufferedReader(new FileReader(caminho));
			String linha;

			while ((linha = br.readLine()) != null) {
				String[] dados = linha.split(" # ");
				if (dados.length >= 5 && dados[1].trim().equals(codigoProcurado.trim())) {
					encontrado = true;
					break; // Encontrou, encerra loop
				}
			}

			br.close();
		} catch (IOException e) {
			System.out.println("Erro ao ler o arquivo: " + e.getMessage());
			return false;
		}

		return encontrado;
	}

	// ==================== EXCLUSÃO ==================== //

	// Exclui produto pelo código
	public boolean excluirProduto(String codigoProcurado) {
		boolean encontrado = false;

		try {
			BufferedReader br = new BufferedReader(new FileReader(caminho));
			BufferedWriter bw = new BufferedWriter(new FileWriter(tempCaminho));
			String linha;

			// Percorre o arquivo, copiando para temporário, exceto o produto a excluir
			while ((linha = br.readLine()) != null) {
				String[] dados = linha.split(" # ");
				if (dados.length >= 5 && dados[1].trim().equals(codigoProcurado.trim())) {
					encontrado = true; // Encontrou, não escreve no temporário
					continue;
				}
				bw.write(linha); // Copia linha válida
				bw.newLine();
			}

			br.close();
			bw.close();

			// Substitui arquivo original pelo temporário
			BufferedReader tempReader = new BufferedReader(new FileReader(tempCaminho));
			BufferedWriter originalWriter = new BufferedWriter(new FileWriter(caminho));

			while ((linha = tempReader.readLine()) != null) {
				originalWriter.write(linha);
				originalWriter.newLine();
			}

			tempReader.close();
			originalWriter.close();

		} catch (IOException e) {
			System.out.println("Erro ao excluir o produto: " + e.getMessage());
			return false;
		}

		return encontrado; // Retorna true se encontrou e excluiu
	}

	// ==================== EDIÇÃO ==================== //

	// Edita produto pelo código
	public boolean editarProduto(String codigo, String novoNome, String novaCategoria, String novoPreco,
			String novaQuantidade) {
		boolean encontrado = false;

		try {
			BufferedReader br = new BufferedReader(new FileReader(caminho));
			BufferedWriter bw = new BufferedWriter(new FileWriter(tempCaminho));
			String linha;

			// Percorre cada linha do arquivo
			while ((linha = br.readLine()) != null) {
				String[] vet = linha.split(" # ");

				if (vet.length < 5) { // Linha inválida, apenas copia
					bw.write(linha);
					bw.newLine();
					continue;
				}

				if (vet[1].trim().equals(codigo.trim())) { // Produto encontrado
					encontrado = true;

					// Atualiza os campos somente se os novos valores forem válidos
					String nome = vet[0].trim();
					if (novoNome != null && !novoNome.trim().isEmpty()) {
						nome = novoNome.trim();
					}

					String categoria = vet[2].trim();
					if (novaCategoria != null && !novaCategoria.trim().isEmpty()) {
						categoria = novaCategoria.trim();
					}

					double preco = Double.parseDouble(vet[3].trim());
					if (novoPreco != null && !novoPreco.trim().isEmpty()) {
						preco = Double.parseDouble(novoPreco.trim());
					}

					int quantidade = Integer.parseInt(vet[4].trim());
					if (novaQuantidade != null && !novaQuantidade.trim().isEmpty()) {
						quantidade = Integer.parseInt(novaQuantidade.trim());
					}

					// Valida os novos dados antes de escrever
					if (!validarNome(nome) || !validarCategoria(categoria) || !validarPreco(preco)
							|| !validarQuantidade(quantidade)) {
						br.close();
						bw.close();
						return false; // Dados inválidos
					}

					// Escreve a linha atualizada
					bw.write(nome + " # " + codigo + " # " + categoria + " # " + preco + " # " + quantidade);
					bw.newLine();
				} else { // Linha que não será alterada
					bw.write(linha);
					bw.newLine();
				}
			}

			br.close();
			bw.close();

			// Substitui arquivo original pelo temporário
			BufferedReader tempReader = new BufferedReader(new FileReader(tempCaminho));
			BufferedWriter originalWriter = new BufferedWriter(new FileWriter(caminho));

			while ((linha = tempReader.readLine()) != null) {
				originalWriter.write(linha);
				originalWriter.newLine();
			}

			tempReader.close();
			originalWriter.close();

		} catch (IOException e) {
			System.out.println("Erro ao editar o produto: " + e.getMessage());
			return false;
		}

		return encontrado;
	}

	// ==================== LISTAGEM ==================== //

	// Retorna todos os produtos em formato de lista de arrays
	public List<String[]> obterTodosProdutos() {
		List<String[]> produtos = new ArrayList<>();
		try {
			BufferedReader br = new BufferedReader(new FileReader(caminho));
			String linha;
			while ((linha = br.readLine()) != null) {
				String[] dados = linha.split(" # ");
				if (dados.length >= 5) { // Adiciona apenas linhas válidas
					produtos.add(dados);
				}
			}
			br.close();
		} catch (IOException e) {
			System.out.println("Erro ao ler os produtos: " + e.getMessage());
		}
		return produtos;
	}

	// ==================== MÉTODOS AUXILIARES ==================== //

	String esNumber[] = { "0", "1", "2", "3", "4", "5", "6", "7", "8", "9" };

	// Valida se string contém apenas números
	public boolean validarNumeros(String x) {
		if (x == null || x.isEmpty())
			return false;

		for (int i = 0; i < x.length(); i++) {
			String a = String.valueOf(x.charAt(i));
			boolean encontrado = false;

			for (String n : esNumber) {
				if (n.equals(a)) {
					encontrado = true;
					break;
				}
			}

			if (!encontrado)
				return false;
		}

		return true;
	}

	// Remove tudo que não é número
	public String removerNaoNumeros(String x) {
		String resultado = "";
		for (int i = 0; i < x.length(); i++) {
			String c = String.valueOf(x.charAt(i));
			if (validarNumeros(c)) { // Se for número, adiciona
				resultado += c;
			}
		}
		return resultado;
	}

	// Checa se a string contém espaço
	public boolean contemEspaco(String texto) {
		return texto.contains(" ");
	}

	// Conta apenas letras
	public int contarLetras(String texto) {
		int contador = 0;
		for (int i = 0; i < texto.length(); i++) {
			if (Character.isLetter(texto.charAt(i))) {
				contador++;
			}
		}
		return contador;
	}

	// Checa se só tem letras e espaços
	public boolean somenteLetras(String texto) {
		for (int i = 0; i < texto.length(); i++) {
			if (!Character.isLetter(texto.charAt(i)) && texto.charAt(i) != ' ') {
				return false;
			}
		}
		return true;
	}

	// Checa se é maiúscula
	public static boolean isMaiuscula(char c) {
		return c >= 'A' && c <= 'Z';
	}

	// Checa se é minúscula
	public static boolean isMinuscula(char c) {
		return c >= 'a' && c <= 'z';
	}

	// Checa se é número
	public static boolean isNumero(char c) {
		return c >= '0' && c <= '9';
	}
}
