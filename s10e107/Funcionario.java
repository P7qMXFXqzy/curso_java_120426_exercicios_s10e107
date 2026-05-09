package s10e107;

public class Funcionario {
	private Integer id;
	private String nome;
	private Double salario;
	
	public Funcionario (Integer id, String nome, Double salario) {
		this.id = id;
		this.nome = nome;
		this.salario = salario;
	}
	
	public Integer getId() {
		return this.id;
	}
	
	public void efetuarAumento(double valorPorcentagem) {
		double valorAumento;
		valorAumento = this.salario * valorPorcentagem / 100;
		this.salario += valorAumento;
	}
	
	public String toString() {
		return ("ID: " + this.id +
				"\nNome: " + this.nome + 
				"\nSalário: " + (String.format("%.2f", this.salario))
				);
	}
}
