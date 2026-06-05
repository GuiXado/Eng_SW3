package Entity;

public class Dragao {
	private String tipo;
	private int nivel = 1;
	private int habilidadeVoo = 1;
	private int habilidadeFogo = 1;
	private int habilidadeForca = 1;
	private int energia = 100;
	
	public Dragao() {
		super();
	}

	public Dragao(String tipo, int nivel, int habilidadeFogo, int habilidadeVoo, int habilidadeForca, int energia) {
		super();
		this.tipo = tipo;
		this.nivel = nivel;
		this.habilidadeFogo = habilidadeFogo;
		this.habilidadeVoo = habilidadeVoo;
		this.habilidadeForca = habilidadeForca;
		this.energia = energia;
	}
	
	public void atualizarHabilidade(int ganho, String tipoTreino) {
		 if (tipoTreino.equals("Voo")) {
		        habilidadeVoo += ganho;

		    } else if (tipoTreino.equals("Fogo")) {
		        habilidadeFogo += ganho;

		    } else if (tipoTreino.equals("Forca")) {
		        habilidadeForca += ganho;
		    }
	}
	
	public void consumirEnergia(int custo) {
	    energia -= custo;
	}

	public String getTipo() {
		return tipo;
	}
	
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	
	public int getNivel() {
		return nivel;
	}
	
	public void setNivel(int nivel) {
		this.nivel = nivel;
	}
	
	public int getHabilidadeVoo() {
		return habilidadeVoo;
	}
	
	public void setHabilidadeVoo(int habilidadeVoo) {
		this.habilidadeVoo = habilidadeVoo;
	}

	public int getHabilidadeFogo() {
		return habilidadeFogo;
	}
	
	public void setHabilidadeFogo(int habilidadeFogo) {
		this.habilidadeFogo = habilidadeFogo;
	}
	
	public int getHabilidadeForca() {
		return habilidadeForca;
	}
	
	public void setHabilidadeForca(int habilidadeForca) {
		this.habilidadeForca = habilidadeForca;
	}

	public int getEnergia() {
		return energia;
	}

	public void setEnergia(int energia) {
		this.energia = energia;
	}

	@Override
	public String toString() {
		return "Dragao [nivel=" + nivel + ", habilidadeVoo=" + habilidadeVoo + ", habilidadeFogo=" + habilidadeFogo
				+ ", habilidadeForca=" + habilidadeForca + ", energia=" + energia + "]";
	}
	
}
