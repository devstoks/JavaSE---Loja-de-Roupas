package frontend;

import java.util.List;
import java.util.Scanner;

import backend.Cliente;
import backend.Produto;

public class Principal {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in); // instancia o Objeto Scanner
		String opcao; // variável que controla o loop principal

		// Loop principal que mantém o sistema em execução até o usuário sair

		do {
			// Exibe o menu principal da loja e lê a opção do usuário
			System.out.println("===== LOJA DE ROUPAS =====");
			System.out.println("1 - Menu Cliente");
			System.out.println("2 - Menu Produto");
			System.out.println("s - Sair");
			System.out.print("Escolha uma opção: ");
			opcao = scanner.nextLine(); // pega a informação do usuário

			switch (opcao) {
			case "1": { // Para Cliente
				menuCliente(scanner);
				break;
			}
			case "2": { // Para Produto
				menuProduto(scanner);
			}
			// Para sair
			case "s":
			case "S":
				System.out.println("Encerrando o sistema...");
				break;
			default:
				System.out.println("Opção inválida, tente novamente.\n"); // Caso digite um valor inválido

			}
		} while (!opcao.equalsIgnoreCase("s")); // Mantém no loop enquanto não digitar "s"

		scanner.close();
	}

	// Método para gerenciar as funções do administrador
	private static void menuProduto(Scanner scanner) {

		String opcao;
		do {
			System.out.println("===== PAINEL DO PRODUTO =====");
			System.out.println("1 - Cadastrar Produto");
			System.out.println("2 - Localizar Produto");
			System.out.println("3 - Editar Produto");
			System.out.println("4 - Excluir Produto");
			System.out.println("5 - Listar Todos os Produtos");
			System.out.println("v - Voltar");
			System.out.print("Escolha uma opção: ");
			opcao = scanner.nextLine();

			switch (opcao) {
			case "1":
				// cadastrarProduto
				cadastrarProduto(scanner);
				break;
			case "2":
				// localizarProduto(scanner);
				localizarProduto(scanner);
				break;
			case "3":
				// editarProduto(scanner);
				editarProduto(scanner);
				break;
			case "4":
				// excluirProduto(scanner);
				excluirProduto(scanner);
				break;

			case "5":
				// exibirTodosProdutos
				exibirTodosProdutos();
				break;
			case "v": // voltar
			case "V":
				System.out.println("Voltando ao menu principal...");
				break;
			default:
				System.out.println("Opção inválida.");
			}

		} while (!opcao.equalsIgnoreCase("v")); // repete enquanto não digita "v"
	}

	// =================== cliente ============================ //
	private static void menuCliente(Scanner scanner) {

		String opcao;
		do {
			System.out.println("===== PAINEL DO CLIENTE =====");
			System.out.println("1 - Cadastrar");
			System.out.println("2 - Localizar");
			System.out.println("3 - Editar");
			System.out.println("4 - Excluir ");
			System.out.println("5 - Exibir total cadastrados");
			System.out.println("6 - Exibir todos os cadastrados");
			System.out.println("v - Voltar");
			System.out.print("Escolha uma opção: ");
			opcao = scanner.nextLine();

			switch (opcao) {
			case "1":
				cadastrarCliente(scanner);
				break;
			case "2":
				// localizarCliente(scanner);
				localizarCliente(scanner);
				break;
			case "3":
				// editarCliente(scanner);
				editarCliente(scanner);
				break;
			case "4":
				// excluirCliente(scanner);
				excluirCliente(scanner);
				break;
			case "5":
				// Exibir total de cadastrados
				exibirTotalClientes();
				break;
			case "6":
				// Exibir todos os clientes cadastrados
				exibirTodosClientes();
				break;
			case "v":
			case "V":
				System.out.println("Voltando ao menu principal...");
				break;
			default:
				System.out.println("Opção inválida.");
			}

		} while (!opcao.equalsIgnoreCase("v")); // repete enquanto não digita "v"
	}

	// Redireciona para cadastro do cliente caso ele ainda não tenha registro
	private static void cadastrarCliente(Scanner scanner) {
		Cliente c = new Cliente(); // instancia o objeto Cliente

		System.out.println("Primeiro, vamos cadastrá-lo."); // Mensagem inicial
		System.out.println("Vamos precisar de algumas informações suas...");

		// Cadastrando nome

		String nomeCompleto; // Armazena o nome completo
		do {
			System.out.print("Nome Completo: ");
			nomeCompleto = scanner.nextLine().trim();
			if (!c.validarNome(nomeCompleto)) {
				System.out.println("Nome inválido, tente novamente!");
			}
		} while (!c.validarNome(nomeCompleto));

		c.setNomeCompleto(nomeCompleto);
		System.out.println("Nome cadastrado com sucesso: " + c.getNomeCompleto());

		// Cadastrando CPF
		String cpf;
		do {
			System.out.print("CPF: ");
			cpf = scanner.nextLine().trim();

			if (!c.validarCpf(cpf)) {
				System.out.println("CPF inválido, tente novamente!");
			}
		} while (!c.validarCpf(cpf));
		c.setCpf(cpf);
		System.out.println("CPF cadastrado com sucesso: " + c.getCpf());

		// Cadastrando Telefone/Celular
		String telefone;
		do {
			System.out.print("Telefone/Celular: ");
			telefone = scanner.nextLine().trim();

			if (!c.validarTelefone(telefone)) {
				System.out.println("Telefone inválido, tente novamente!");
			}
		} while (!c.validarTelefone(telefone));
		c.setTelefone(telefone);
		System.out.println("Telefone cadastrado com sucesso: " + c.getTelefone());

		// Cadastrando Data de Nascimento
		String dataNascimento;
		do {
			System.out.print("Data de Nascimento (DD/MM/AAAA): ");
			dataNascimento = scanner.nextLine().trim();

			if (!c.validarDataNascimento(dataNascimento)) {
				System.out.println("Data de nascimento inválida, tente novamente!");
			}
		} while (!c.validarDataNascimento(dataNascimento));
		c.setDataNascimento(dataNascimento);
		System.out.println("Data de nascimento cadastrada com sucesso: " + c.getDataNascimento());

		// Cadastrando CEP
		String cep;
		do {
			System.out.print("CEP: ");
			cep = scanner.nextLine().trim();

			if (!c.validarCep(cep)) {
				System.out.println("CEP inválido, tente novamente!");
			}
		} while (!c.validarCep(cep));
		c.setCep(cep);
		System.out.println("CEP cadastrado com sucesso: " + c.getCep());

		// Cadastrando Endereço
		String endereco;
		do {
			System.out.print("Endereço: ");
			endereco = scanner.nextLine().trim();

			if (!c.validarEndereco(endereco)) {
				System.out.println("Endereço inválido, tente novamente!");
			}
		} while (!c.validarEndereco(endereco));
		c.setEndereco(endereco);
		System.out.println("Endereço cadastrado com sucesso: " + c.getEndereco());

		// Cadastrando Email
		String email;
		do {
			System.out.print("E-mail: ");
			email = scanner.nextLine().trim();

			if (!c.validarEmail(email)) {
				System.out.println("E-mail inválido, tente novamente!");
			}
		} while (!c.validarEmail(email));
		c.setEmail(email);
		System.out.println("E-mail cadastrado com sucesso: " + c.getEmail());

		// Cadastrando Senha
		String senha;
		do {
			System.out.print("Senha: ");
			senha = scanner.nextLine().trim();

			if (!c.validarSenha(senha)) {
				System.out.println("Senha inválida, tente novamente!");
			}
		} while (!c.validarSenha(senha));
		c.setSenha(senha);
		System.out.println("Senha cadastrada com sucesso: " + c.getSenha());

		// Finalização
		if (c.cadastrar()) {
			System.out.println("\nCadastro concluído com sucesso!");
		} else {
			System.out.println("\nErro ao cadastrar!");
		}
	}

	// Método para Localizar Cliente
	private static void localizarCliente(Scanner scanner) {

		Cliente c = new Cliente();

		System.out.println("Localizar Cliente...");

		System.out.print("Qual Cpf da conta que deseja localizar? ");
		String cpf = scanner.nextLine();

		if (!c.validarCpf(cpf)) {
			System.out.println("Não foi possível localizar o cpf");
		} else {
			if (c.existeCliente(cpf)) {
				System.out.println("Encontrado!");
				c.verDados(cpf);
			} else {
				System.out.println("Ops! Cliente não encontrado!");
			}
		}
	}

	// Método para editar Cliente
	private static void editarCliente(Scanner scanner) {
		Cliente c = new Cliente();

		System.out.print("Qual CPF da conta que deseja localizar? ");
		String cpf = scanner.nextLine();

		// Verifica se o cliente existe
		if (!c.existeCliente(cpf)) {
			System.out.println("Não foi possível localizar o CPF.");
			return;
		}

		// Cria um objeto Cliente apenas com os novos valores
		Cliente atualizado = new Cliente();

		System.out.println("\nEscolha o campo que deseja editar:");
		System.out.println(
				"1 - Nome\n2 - Telefone\n3 - Data Nascimento\n4 - CEP\n5 - Endereço\n6 - E-mail\n7 - Senha\nV - Sair");
		System.out.print("Opção: ");
		String opc = scanner.nextLine();

		switch (opc) {
		case "1":
			System.out.print("Novo Nome: ");
			atualizado.setNomeCompleto(scanner.nextLine());
			break;
		case "2":
			System.out.print("Novo Telefone: ");
			atualizado.setTelefone(scanner.nextLine());
			break;
		case "3":
			System.out.print("Nova Data de Nascimento: ");
			atualizado.setDataNascimento(scanner.nextLine());
			break;
		case "4":
			System.out.print("Novo CEP: ");
			atualizado.setCep(scanner.nextLine());
			break;
		case "5":
			System.out.print("Novo Endereço: ");
			atualizado.setEndereco(scanner.nextLine());
			break;
		case "6":
			System.out.print("Novo E-mail: ");
			atualizado.setEmail(scanner.nextLine());
			break;
		case "7":
			System.out.print("Nova Senha: ");
			atualizado.setSenha(scanner.nextLine());
			break;
		case "v":
		case "V":
			System.out.println("Voltando ao menu...");
			return; // Sai sem tentar atualizar
		default:
			System.out.println("Opção inválida!");
			return; // Sai sem tentar atualizar
		}

		// Chama o backend para atualizar o cliente
		boolean atualizadoSucesso = c.editar(cpf, atualizado);

		if (atualizadoSucesso) {
			System.out.println("Cliente atualizado com sucesso!");
		} else {
			System.out.println("Erro ao atualizar o cliente. Verifique os dados inseridos.");
		}
	}

	// Método para exibir a quantidade de clientes cadastrados
	public static void exibirTotalClientes() {
		Cliente c = new Cliente();
		System.out.println("\n=== TOTAL DE CLIENTES CADASTRADOS ===");
		System.out.println("Total de clientes: " + c.contarClientes());
		System.out.println("===============================");
	}

	// Método para exibir todos os Clientes
	public static void exibirTodosClientes() {
		Cliente c = new Cliente();
		List<String[]> clientes = c.obterTodosClientes();

		if (clientes.isEmpty()) {
			System.out.println("Nenhum cliente encontrado.");
		} else {
			System.out.println("\n=== TODOS OS CLIENTES CADASTRADOS ===");
			int contador = 1;
			for (String[] dados : clientes) {
				System.out.println("\nCliente #" + contador++);
				System.out.println("-----------------------------");
				System.out.println("Nome: " + dados[0]);
				System.out.println("CPF: " + dados[1]);
				System.out.println("Telefone: " + dados[2]);
				System.out.println("Data de Nascimento: " + dados[3]);
				System.out.println("CEP: " + dados[4]);
				System.out.println("Endereço: " + dados[5]);
				System.out.println("E-mail: " + dados[6]);
				System.out.println("Senha: " + dados[7]);
				System.out.println("-----------------------------");
			}
		}
	}

	// Método para excluir Cliente
	private static void excluirCliente(Scanner scanner) {
		Cliente c = new Cliente();

		System.out.print("Digite o CPF do cliente que deseja excluir: ");
		String cpf = scanner.nextLine();

		if (cpf == null || cpf.isEmpty()) {
			System.out.println("CPF inválido!");
			return;
		}

		// Chama o backend para excluir
		boolean excluido = c.excluirCliente(cpf);

		// Mostra mensagem
		if (excluido) {
			System.out.println("\nCliente com CPF " + cpf + " foi excluído com sucesso!\n\n");
		} else {
			System.out.println("\nCliente com CPF " + cpf + " não encontrado.\n\n");
		}
	}

// ==================== PRODUTO ==============================

	// CADASTRAR PRODUTO
	private static void cadastrarProduto(Scanner scanner) {
		Produto p = new Produto();

		System.out.println("Vamos cadastrar um novo produto!");
		System.out.println("Por favor, insira as informações abaixo com atenção...");

		// NOME DO PRODUTO
		String nomeProduto; // armazena o nome do produto
		do { // loop para pegar o nome do produto
			System.out.print("Nome do produto: "); // mensagem para o usuário
			nomeProduto = scanner.nextLine().trim(); // pega a informação digitada pelo usuário

			if (nomeProduto.isEmpty()) { // valida se está vazio
				System.out.println("Ops! O nome do produto não pode estar vazio."); // exibe uma mensagem de erro, caso
																					// vazio
			} else if (nomeProduto.length() < 3) { // valida se tem pelo menos 3 caracteres
				System.out.println("Ops! O nome deve ter pelo menos 3 caracteres."); // exibe uma mensagem de erro caso
																						// vazio
			}

		} while (!p.validarNome(nomeProduto)); // se tudo estiver errado repete o loop

		p.setNome(nomeProduto);
		System.out.println("Nome cadastrado com sucesso: " + p.getNome());

		// CÓDIGO DO PRODUTO
		String codigo;
		do {
			System.out.print("Código do produto: ");
			codigo = scanner.nextLine().trim();

			if (codigo.isEmpty()) {
				System.out.println("Ops! O código não pode estar vazio.");
			} else if (!validarNumeros(codigo)) { // verifica se tem apenas números
				System.out.println("Ops! O código só pode conter números.");
			}

		} while (!p.validarCodigo(codigo));

		p.setCodigo(codigo);
		System.out.println("Código cadastrado com sucesso: " + p.getCodigo());

		// CATEGORIA
		String categoria;
		do {
			System.out.print("Categoria: ");
			categoria = scanner.nextLine().trim();

			if (categoria.isEmpty()) {
				System.out.println("Ops! A categoria não pode estar vazia.");
			} else if (categoria.length() < 3) {
				System.out.println("Ops! A categoria deve ter pelo menos 3 letras.");
			}

		} while (!p.validarCategoria(categoria));

		p.setCategoria(categoria);
		System.out.println("Categoria cadastrada com sucesso: " + p.getCategoria());

		// PREÇO
		double preco = 0;
		boolean precoValido;
		do {
			precoValido = true;
			System.out.print("Preço: ");
			String entrada = scanner.nextLine().trim();

			try {
				preco = Double.parseDouble(entrada);
				if (preco <= 0) {
					System.out.println("Ops! O preço deve ser maior que zero.");
					precoValido = false;
				}
			} catch (NumberFormatException e) {
				System.out.println("Formato inválido! Digite apenas números (ex: 29.90).");
				precoValido = false;
			}

		} while (!precoValido);

		p.setPreco(preco);
		System.out.println("Preço cadastrado com sucesso: R$" + p.getPreco());

		// QUANTIDADE
		int quantidade = 0;
		boolean qtdValida;
		do {
			qtdValida = true;
			System.out.print("Quantidade em estoque: ");
			String entrada = scanner.nextLine().trim();

			try {
				quantidade = Integer.parseInt(entrada);
				if (quantidade < 0) {
					System.out.println("Ops! A quantidade não pode ser negativa.");
					qtdValida = false;
				}
			} catch (NumberFormatException e) {
				System.out.println("Formato inválido! Digite apenas números inteiros.");
				qtdValida = false;
			}

		} while (!qtdValida);

		p.setQuantidadeEstoque(quantidade);
		System.out.println("Quantidade cadastrada com sucesso: " + p.getQuantidadeEstoque() + " unidades");

		// FINALIZAÇÃO
		if (p.cadastrar() != false) {
			System.out.println("\nProduto cadastrado com sucesso!");
		} else {
			System.out.println("\nErro!");
		}

	}

	private static void localizarProduto(Scanner scanner) {

		Produto p = new Produto();

		System.out.println("Localizar Produto...");

		System.out.print("Qual Código do produto que deseja localizar?");
		String codigo = scanner.nextLine();

		if (!p.validarCodigo(codigo)) {
			System.out.println("Não foi possível localizar o Produto");
		} else {
			p.localizarPorCodigo(codigo);
		}
	}

	// Método para editar Produto
	private static void editarProduto(Scanner scanner) {
		Produto p = new Produto();

		System.out.print("Digite o código do produto que deseja editar: ");
		String codigo = scanner.nextLine();

		// Verifica se o produto existe
		if (!p.existeProduto(codigo)) {
			System.out.println("Produto não encontrado!");
			return;
		}

		// Variáveis para novos valores
		String novoNome = null;
		String novaDescricao = null;
		String novoPreco = null;
		String novaQuantidade = null;

		System.out.println("\nEscolha o campo que deseja editar:");
		System.out.println("1 - Nome\n2 - Preço\n3 - Quantidade\nV - Voltar");
		System.out.print("Opção: ");
		String opc = scanner.nextLine();

		switch (opc) {
		case "1":
			System.out.print("Novo Nome: ");
			novoNome = scanner.nextLine();
			break;
		case "2":
			System.out.print("Novo Preço: ");
			novoPreco = scanner.nextLine();
			break;
		case "3":
			System.out.print("Nova Quantidade: ");
			novaQuantidade = scanner.nextLine();
			break;
		case "v":
		case "V":
			System.out.println("Voltando ao menu...");
			return;
		default:
			System.out.println("Opção inválida!");
			return;
		}

		boolean atualizado = p.editarProduto(codigo, novoNome, novaDescricao, novoPreco, novaQuantidade);

		if (atualizado) {
			System.out.println("Produto atualizado com sucesso!");
		} else {
			System.out.println("Erro ao atualizar o produto.");
		}
	}

	// Método para excluir Produto
	private static void excluirProduto(Scanner scanner) {
		Produto p = new Produto();

		System.out.print("Digite o código do produto que deseja excluir: ");
		String codigo = scanner.nextLine();

		if (codigo == null || codigo.isEmpty()) {
			System.out.println("Código inválido!");
			return;
		}

		boolean excluido = p.excluirProduto(codigo);

		if (excluido) {
			System.out.println("\nProduto com código " + codigo + " foi excluído com sucesso!\n\n");
		} else {
			System.out.println("\nProduto com código " + codigo + " não encontrado.\n\n");
		}
	}

	// Método para exibir todos os produtos
	public static void exibirTodosProdutos() {
		Produto p = new Produto();
		List<String[]> produtos = p.obterTodosProdutos();

		if (produtos.isEmpty()) {
			System.out.println("Nenhum produto encontrado.");
		} else {
			System.out.println("\n=== TODOS OS PRODUTOS CADASTRADOS ===");
			int contador = 1;
			for (String[] dados : produtos) {
				System.out.println("\nProduto #" + contador++);
				System.out.println("-----------------------------");
				System.out.println("Nome: " + dados[0]);
				System.out.println("Código: " + dados[1]);
				System.out.println("Categoria: " + dados[2]);
				System.out.println("Preço: R$ " + dados[3]);
				System.out.println("Quantidade em Estoque: " + dados[4]);
				System.out.println("-----------------------------");
			}
		}
	}

	// Área de tratamento

	public static String esNumber[] = { "0", "1", "2", "3", "4", "5", "6", "7", "8", "9" };

	// Valida se todos os caracteres da string estão em esNumber

	public static boolean validarNumeros(String x) {

		if (x == null || x.isEmpty())
			return false;

		for (int i = 0; i < x.length(); i++) {
			String a = String.valueOf(x.charAt(i)); // converte char para String
			boolean encontrado = false;

			for (String n : esNumber) {
				if (n.equals(a)) {
					encontrado = true;
					break;
				}
			}

			if (!encontrado)
				return false; // caractere não está no esNumber
		}

		return true; // todos os caracteres estão no esNumber
	}

	// Remove todos os caracteres que não são números
	public static String removerNaoNumeros(String x) {
		String resultado = "";
		for (int i = 0; i < x.length(); i++) {
			String c = String.valueOf(x.charAt(i));
			if (validarNumeros(c)) { // só adiciona se for número
				resultado += c;
			}
		}
		return resultado;
	}

	public static boolean contemEspaco(String texto) {
		return texto.contains(" ");
	}

	public static int contarLetras(String texto) {
		int contador = 0;
		for (int i = 0; i < texto.length(); i++) {
			if (Character.isLetter(texto.charAt(i))) {
				contador++;
			}
		}
		return contador;
	}

	public static boolean somenteLetras(String texto) {
		for (int i = 0; i < texto.length(); i++) {
			if (!Character.isLetter(texto.charAt(i)) && texto.charAt(i) != ' ') {
				return false;
			}
		}
		return true;
	}

	// Verifica se o caractere é maiúsculo
	public static boolean isMaiuscula(char c) {
		return c >= 'A' && c <= 'Z';
	}

	// Verifica se o caractere é minúsculo
	public static boolean isMinuscula(char c) {
		return c >= 'a' && c <= 'z';
	}

	// Verifica se o caractere é número
	public static boolean isNumero(char c) {
		return c >= '0' && c <= '9';
	}

}
