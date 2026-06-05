package Control;
import java.util.ArrayList;
import java.util.List;

import Entity.Dragao;
import Entity.Treino;

public class ControleTreinoDragao {
	List<Treino> treino = new ArrayList<>();
	
	public ControleTreinoDragao() {
							//tipo, custo, ganho
        treino.add(new Treino("Voo", 10, 20));
        treino.add(new Treino("Fogo", 15, 30));
        treino.add(new Treino("Forca", 15, 40));
    }
	
	public boolean iniciarTreino(Dragao dg, int opcTreino) {
		Treino tipoTreino = buscaTreino(opcTreino);
		
		if (!verificaEnergia(dg, tipoTreino)) {
			return false;
		}
		
		aplicarTreino(dg, tipoTreino);
		return true;
	}
	
	private boolean verificaEnergia(Dragao dg, Treino tipoTreino) {
			return (dg.getEnergia() - tipoTreino.getCustoEnergia()) >= 10;
	}
	
	private Treino buscaTreino(int opcTreino) {
		//seleciona o treino escolhido baseado na opção do menu
		return treino.get(opcTreino - 1);
	}
	
	private void aplicarTreino(Dragao dg, Treino tipoTreino) {
		//reduz o nivel de energia e aumenta a habilidade baseado no treino escolhido
		dg.consumirEnergia(tipoTreino.getCustoEnergia());
		dg.atualizarHabilidade(tipoTreino.getGanhoHabilidade(),tipoTreino.getTipo());
	}
	
	public String exibeStatus(Dragao dg) {
		return dg.toString();
	}
}
