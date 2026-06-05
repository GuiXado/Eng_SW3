package Entity;

public class Treino {
	private String tipo;
	private int custoEnergia;
	private int ganhoHabilidade;
	
	public Treino() {
		
	}
	
	public Treino(String tipo, int custoEnergia, int ganhoHabilidade) {
		this.tipo = tipo;
		this.custoEnergia = custoEnergia;
		this.ganhoHabilidade = ganhoHabilidade;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public int getCustoEnergia() {
		return custoEnergia;
	}

	public void setCustoEnergia(int custoEnergia) {
		this.custoEnergia = custoEnergia;
	}

	public int getGanhoHabilidade() {
		return ganhoHabilidade;
	}

	public void setGanhoHabilidade(int ganhoHabilidade) {
		this.ganhoHabilidade = ganhoHabilidade;
	}
		
}
