/*Fazer um programa para ler um número inteiro N e depois os dados (id, nome e salario) de N funcionários. Não deve 
 * haver repetição de id. Em seguida, efetuar o aumento de X por cento no salário de um determinado funcionário. 
 * Para isso, o programa deve ler um id e o valor X. Se o id informado não existir, mostrar uma mensagem e abortar 
 * a operação. Ao final, mostrar a listagem atualizada dos funcionários, conforme exemplos. Lembre-se de aplicar a 
 * técnica de encapsulamento para não permitir que o salário possa ser mudado livremente. Um salário só pode ser 
 * aumentado com base em uma operação de aumento por porcentagem dada.
 */

package s10e107;

import java.util.Scanner;
import java.util.List;
import java.util.Locale;
import java.util.ArrayList;

public class Main {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner scanner = new Scanner(System.in);
		List<Funcionario> funcionarios = new ArrayList<>();
		
		int quantidadeRegistros, id, idBusca;
		String nome;
		double salario, porcentagemAumento;
		
		System.out.println("Digite a quantidade de registros:");
		quantidadeRegistros = scanner.nextInt();
		
		//primeiro inserir a quantidade de funcionários de acordo com a quantidade de registros inserido.
		for (int i=0; i < quantidadeRegistros; i++) {
			System.out.println("Digite um ID:");
			id = scanner.nextInt();
			
			while (idJaExiste(funcionarios, id)) {
				System.out.println("Este ID já está em uso, digite outro:");
				id = scanner.nextInt();
			}
			
			scanner.nextLine();
			System.out.println("Digite um nome:");
			nome = scanner.nextLine();
			System.out.println("Digite um salário:");
			salario = scanner.nextDouble();
			
			funcionarios.add(new Funcionario(id, nome, salario));
		}
		
		//então ler id do funcionário que receberá o aumento.
		System.out.println("Digite o id do funcionário do aumento:");
		idBusca = scanner.nextInt();
		
		//encontrar objeto com o id inserido, então executar aumento
		Funcionario funcionarioEncontrado = funcionarios.stream().filter(obj -> obj.getId() == idBusca).findFirst().orElse(null);
		if (funcionarioEncontrado == null) {
			System.out.println("Funcionário não encontrado. Finalizando...");
		}
		else {			
				//executar aumento ao encontrar id.
				System.out.println("Em quantos % será o aumento do salário desse funcionário?");
				porcentagemAumento = scanner.nextDouble();
				funcionarioEncontrado.efetuarAumento(porcentagemAumento);
				
				//Mostrar lista de funcionários após alterações:
				for (Funcionario funcionarioAtual : funcionarios) {
					System.out.println(funcionarioAtual.toString());
					System.out.println("");
				}
		}
		

		scanner.close();
	}
	
	public static boolean idJaExiste(List<Funcionario> funcionarios, int id) {
		
		for (Funcionario funcionario : funcionarios) {
			if (funcionario.getId() == id) {
				return true;
			}
		}
		return false;
	}

	public static Funcionario encontrarFuncionario(List<Funcionario> funcionarios, int id) {
		return funcionarios.stream()
				.filter(obj -> obj.getId() == id)
				.findFirst()
				.orElse(null);
	}
}
