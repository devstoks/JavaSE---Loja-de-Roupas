package backend;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Cliente extends Pessoa {

	// Caminhos
	private String caminho = "C:\\Users\\mattc\\Documents\\Step\\Java SE\\workspace_final\\FinalProject\\src\\files\\clientes.txt";
	private String tempCaminho = "C:\\Users\\mattc\\Documents\\Step\\Java SE\\workspace_final\\FinalProject\\src\\files\\temp.txt";

	// Atributos
	private String dataNascimento;
	private String email;
	private String senha;

	// Gets e Sets

	public String getDataNascimento() {
		return dataNascimento;
	}

	public void setDataNascimento(String dataNascimento) {
		this.dataNascimento = dataNascimento;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}

	// ====================== MÉTODOS ============================== //

	// Método para Validar o Nome Completo
	public boolean validarNome(String nomeCompleto) {
		if (nomeCompleto == null || nomeCompleto.isEmpty()) {
			return false;
		}

		// Remove espaços duplos
		while (nomeCompleto.contains("  ")) {
			int posicao = nomeCompleto.indexOf("  ");
			nomeCompleto = nomeCompleto.substring(0, posicao) + nomeCompleto.substring(posicao + 1);
		}

		// Verifica se tem pelo menos nome e sobrenome
		if (!nomeCompleto.contains(" ")) {
			return false;
		}

		// Verifica se contém apenas letras e espaços
		if (!somenteLetras(nomeCompleto)) {
			return false;
		}

		// Separa as partes do nome
		String[] partes = nomeCompleto.split(" ");

		// Verifica se há pelo menos duas partes com 3 letras ou mais
		if (partes.length < 2) {
			return false;
		}

		// Valida o tamanho do primeiro nome e do primeiro sobrenome
		if (partes[0].length() < 3 || partes[1].length() < 3) {
			return false;
		}

		// Se tudo estiver certo
		return true;
	}

	// Método para validar CPF
	public boolean validarCpf(String cpf) {
		if (cpf == null || cpf.isEmpty()) {
			return false;
		}

		// Remove tudo que não for número
		String cpfLimpo = "";
		for (int i = 0; i < cpf.length(); i++) {
			char c = cpf.charAt(i);
			if (isNumero(c)) {
				cpfLimpo += c;
			}
		}

		// Verifica se tem exatamente 11 números
		if (cpfLimpo.length() != 11) {
			return false;
		}

		// Se passou por todas as verificações, é válido
		return true;
	}

	// Método para validar EMAIL
	public boolean validarEmail(String email) {
		if (email == null || email.isEmpty()) {
			return false;
		}

		// Verifica se contém "@" e "."
		if (!email.contains("@") || !email.contains(".")) {
			return false;
		}

		// "@" não pode estar no início ou no fim
		int atPos = email.indexOf("@");
		if (atPos == 0 || atPos == email.length() - 1) {
			return false;
		}

		// "." deve vir depois de "@"
		int dotPos = email.lastIndexOf(".");
		if (dotPos < atPos + 1 || dotPos == email.length() - 1) {
			return false;
		}

		return true;
	}

	// Método para validar Senha
	public boolean validarSenha(String senha) {
		if (senha == null || senha.isEmpty()) {
			return false;
		}

		if (senha.length() < 6) {
			return false;
		}

		boolean temLetra = false;
		boolean temNumero = false;

		for (int i = 0; i < senha.length(); i++) {
			char c = senha.charAt(i);
			if ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z'))
				temLetra = true;
			if (c >= '0' && c <= '9')
				temNumero = true;
		}

		return temLetra && temNumero;
	}

	// Método para validar Telefone
	public boolean validarTelefone(String telefone) {
		if (telefone == null || telefone.isEmpty()) {
			return false;
		}

		String numeros = "";
		for (int i = 0; i < telefone.length(); i++) {
			char c = telefone.charAt(i);
			if (isNumero(c))
				numeros += c;
		}

		return numeros.length() == 10 || numeros.length() == 11;
	}

	// Método para validar Cep
	public boolean validarCep(String cep) {
		if (cep == null || cep.isEmpty()) {
			return false;
		}

		String numeros = "";
		for (int i = 0; i < cep.length(); i++) {
			char c = cep.charAt(i);
			if (isNumero(c))
				numeros += c;
		}

		return numeros.length() == 8;
	}

	// Método para validar Endereço
	public boolean validarEndereco(String endereco) {
		int totalLetras = contarLetras(endereco);
		boolean temEspaco = contemEspaco(endereco);
		return endereco != null && totalLetras >= 3 && temEspaco;
	}

	public boolean validarDataNascimento(String dataNascimento) {
		if (dataNascimento == null || dataNascimento.isEmpty()) {
			return false;
		}

		// Espera formato DD/MM/AAAA
		if (dataNascimento.indexOf("/") != 2 || dataNascimento.lastIndexOf("/") != 5) {
			return false;
		}

		String[] partes = dataNascimento.split("/");
		if (partes.length != 3)
			return false;

		String diaStr = partes[0];
		String mesStr = partes[1];
		String anoStr = partes[2];

		if (!somenteNumeros(diaStr) || !somenteNumeros(mesStr) || !somenteNumeros(anoStr)) {
			return false;
		}

		int dia = Integer.parseInt(diaStr);
		int mes = Integer.parseInt(mesStr);
		int ano = Integer.parseInt(anoStr);

		if (mes < 1 || mes > 12)
			return false;

		int[] diasNoMes = { 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };

		// Simples verificação de ano bissexto
		if (ano % 4 == 0 && ano % 100 != 0 || ano % 400 == 0) {
			diasNoMes[1] = 29;
		}

		if (dia < 1 || dia > diasNoMes[mes - 1])
			return false;

		return true;
	}

	// Função auxiliar para validar se uma string tem apenas números
	private boolean somenteNumeros(String str) {
		for (int i = 0; i < str.length(); i++) {
			if (!isNumero(str.charAt(i)))
				return false;
		}
		return true;
	}

	// Método que valida todos os campos de uma vez
	public boolean validarTodosCampos() {
		return validarNome(nomeCompleto) && validarCpf(cpf) && validarEmail(email)
				&& validarDataNascimento(dataNascimento) && validarEndereco(endereco) && validarSenha(senha)
				&& validarTelefone(telefone);
	}

	// Método para Cadastrar
	public boolean cadastrar() {
		// Verifica primeiro se todos os campos são válidos
		if (!validarTodosCampos()) {
			return false;
		}
		try {
			FileWriter fw = new FileWriter(caminho, true);
			BufferedWriter bw = new BufferedWriter(fw);

			bw.write(nomeCompleto + " # " + cpf + " # " + telefone + " # " + dataNascimento + " # " + cep + " # "
					+ endereco + " # " + email + " # " + senha);
			bw.newLine();

			bw.close();
			fw.close();

		} catch (IOException e) {
			return false;
		}

		return true;
	}

	// Verifica se um cliente existe pelo CPF e retorna boolean
	public boolean existeCliente(String cpfProcurado) {
		if (cpfProcurado == null || cpfProcurado.isEmpty()) {
			System.out.println("CPF inválido!");
			return false;
		}

		try {
			FileReader fr = new FileReader(caminho);
			BufferedReader br = new BufferedReader(fr);
			String linha;

			while ((linha = br.readLine()) != null) {
				String[] dados = linha.split(" # "); // mesmo separador usado no arquivo
				if (dados.length >= 8 && dados[1].equals(cpfProcurado)) {
					br.close();
					fr.close();
					return true; // encontrou
				}
			}

			br.close();
			fr.close();
			return false; // não encontrou

		} catch (IOException e) {
			System.out.println("Erro ao ler o arquivo: " + e.getMessage());
			return false;
		}
	}

	// Localizar cliente pelo CPF e retornar os dados
	public String[] localizar(String cpfProcurado) {
		if (cpfProcurado == null || cpfProcurado.isEmpty()) {
			System.out.println("CPF inválido!");
			return null;
		}

		try {
			FileReader fr = new FileReader(caminho);
			BufferedReader br = new BufferedReader(fr);
			String linha;

			while ((linha = br.readLine()) != null) {
				String[] dados = linha.split(" # "); // usar sempre o mesmo separador
				if (dados.length >= 8 && dados[1].equals(cpfProcurado)) {
					br.close();
					fr.close();
					return dados; // retorna os dados completos
				}
			}

			br.close();
			fr.close();
			return null; // não encontrou

		} catch (IOException e) {
			System.out.println("Erro ao ler o arquivo: " + e.getMessage());
			return null;
		}
	}

	// Ver dados chama localizar e exibe se encontrou
	public void verDados(String cpfProcurado) {
		String[] dados = localizar(cpfProcurado); // chama localizar

		if (dados != null) {
			System.out.println("\nCliente encontrado!");
			System.out.println("-----------------------------");
			System.out.println("Nome: " + dados[0]);
			System.out.println("CPF: " + dados[1]);
			System.out.println("Telefone: " + dados[2]);
			System.out.println("Data de Nascimento: " + dados[3]);
			System.out.println("CEP: " + dados[4]);
			System.out.println("Endereço: " + dados[5]);
			System.out.println("E-mail: " + dados[6]);
			System.out.println("Senha: " + dados[7]);
		} else {
			System.out.println("Cliente não encontrado!");
		}
	}

	// Edita os dados
	public boolean editar(String cpf, Cliente atualizado) {
		boolean encontrado = false;

		try {
			BufferedReader br = new BufferedReader(new FileReader(caminho));
			BufferedWriter bw = new BufferedWriter(new FileWriter(tempCaminho));

			String linha;
			while ((linha = br.readLine()) != null) {
				String[] vet = linha.split(" # ");

				if (vet.length < 8) { // linha inválida, apenas copia
					bw.write(linha);
					bw.newLine();
					continue;
				}

				if (vet[1].trim().equals(cpf.trim())) {
					encontrado = true;

					// Mantém valores antigos se o novo for nulo ou vazio
					String nome = vet[0].trim();
					if (atualizado.getNomeCompleto() != null && !atualizado.getNomeCompleto().trim().isEmpty()) {
						nome = atualizado.getNomeCompleto().trim();
					}

					String telefone = vet[2].trim();
					if (atualizado.getTelefone() != null && !atualizado.getTelefone().trim().isEmpty()) {
						telefone = atualizado.getTelefone().trim();
					}

					String dataNascimento = vet[3].trim();
					if (atualizado.getDataNascimento() != null && !atualizado.getDataNascimento().trim().isEmpty()) {
						dataNascimento = atualizado.getDataNascimento().trim();
					}

					String cep = vet[4].trim();
					if (atualizado.getCep() != null && !atualizado.getCep().trim().isEmpty()) {
						cep = atualizado.getCep().trim();
					}

					String endereco = vet[5].trim();
					if (atualizado.getEndereco() != null && !atualizado.getEndereco().trim().isEmpty()) {
						endereco = atualizado.getEndereco().trim();
					}

					String email = vet[6].trim();
					if (atualizado.getEmail() != null && !atualizado.getEmail().trim().isEmpty()) {
						email = atualizado.getEmail().trim();
					}

					String senha = vet[7].trim();
					if (atualizado.getSenha() != null && !atualizado.getSenha().trim().isEmpty()) {
						senha = atualizado.getSenha().trim();
					}

					// Valida os valores diretamente
					if (!validarNome(nome) || !validarTelefone(telefone) || !validarDataNascimento(dataNascimento)
							|| !validarCep(cep) || !validarEndereco(endereco) || !validarEmail(email)
							|| !validarSenha(senha)) {
						br.close();
						bw.close();
						return false; // algum dado inválido
					}

					// Escreve a linha completa editada
					bw.write(nome + " # " + cpf + " # " + telefone + " # " + dataNascimento + " # " + cep + " # "
							+ endereco + " # " + email + " # " + senha);
					bw.newLine();
				} else {
					// Linha não corresponde ao CPF, apenas copia
					bw.write(linha);
					bw.newLine();
				}
			}

			br.close();
			bw.close();

			// Substitui arquivo original pelo temporário
			br = new BufferedReader(new FileReader(tempCaminho));
			bw = new BufferedWriter(new FileWriter(caminho));

			while ((linha = br.readLine()) != null) {
				bw.write(linha);
				bw.newLine();
			}

			br.close();
			bw.close();

		} catch (IOException e) {
			return false;
		}

		return encontrado;
	}

	// Método para obter todos os clientes cadastrados
	public List<String[]> obterTodosClientes() {
		List<String[]> clientes = new ArrayList<>();

		try {
			BufferedReader br = new BufferedReader(new FileReader(caminho));
			String linha;

			while ((linha = br.readLine()) != null) {
				// Ignora linhas vazias ou mal formatadas
				if (linha.trim().isEmpty() || !linha.contains("#")) {
					continue;
				}

				// Divide os dados com base no separador
				String[] vet = linha.split(" # ");

				// Garante que tenha todos os campos necessários
				if (vet.length >= 8) {
					clientes.add(vet);
				}
			}

			br.close();

		} catch (IOException e) {
			System.out.println("Erro ao ler o arquivo de clientes.");
		}

		return clientes;
	}

	// Método para excluir
	public boolean excluirCliente(String cpfProcurado) {
		boolean encontrado = false;

		try {
			BufferedReader br = new BufferedReader(new FileReader(caminho));
			BufferedWriter bw = new BufferedWriter(new FileWriter(tempCaminho));
			String linha;

			while ((linha = br.readLine()) != null) {
				String[] dados = linha.split(" # ");
				if (dados.length >= 8 && dados[1].equals(cpfProcurado)) {
					encontrado = true; // encontrou e não escreve no temporário
					continue;
				}
				bw.write(linha); // escreve todas as outras linhas
				bw.newLine();
			}

			br.close();
			bw.close();

			// Agora substitui o arquivo original pelo temporário
			BufferedReader tempReader = new BufferedReader(new FileReader(tempCaminho));
			BufferedWriter originalWriter = new BufferedWriter(new FileWriter(caminho));

			while ((linha = tempReader.readLine()) != null) {
				originalWriter.write(linha);
				originalWriter.newLine();
			}

			tempReader.close();
			originalWriter.close();

		} catch (IOException e) {
			System.out.println("Erro ao excluir o cliente: " + e.getMessage());
			return false;
		}

		return encontrado; // retorna true se encontrou e excluiu, false se não encontrou
	}

	// Método para contar quantos clientes estão cadastrados
	public int contarClientes() {
		int contador = 0;
		try {
			BufferedReader br = new BufferedReader(new FileReader(caminho));
			String linha;

			while ((linha = br.readLine()) != null) {
				if (!linha.trim().isEmpty() && linha.contains("#")) {
					contador++;
				}
			}

			br.close();
		} catch (IOException e) {
			System.out.println("Erro ao contar clientes: " + e.getMessage());
		}

		return contador;
	}

	// Área de tratamento

	String esNumber[] = { "0", "1", "2", "3", "4", "5", "6", "7", "8", "9" };

	// Valida se todos os caracteres da string estão em esNumber

	public boolean validarNumeros(String x) {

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
	public String removerNaoNumeros(String x) {
		String resultado = "";
		for (int i = 0; i < x.length(); i++) {
			String c = String.valueOf(x.charAt(i));
			if (validarNumeros(c)) { // só adiciona se for número
				resultado += c;
			}
		}
		return resultado;
	}

	public boolean contemEspaco(String texto) {
		return texto.contains(" ");
	}

	public int contarLetras(String texto) {
		int contador = 0;
		for (int i = 0; i < texto.length(); i++) {
			if (Character.isLetter(texto.charAt(i))) {
				contador++;
			}
		}
		return contador;
	}

	public boolean somenteLetras(String texto) {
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
