import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ListaEstudantes {
    private List<Estudante> estudantes;

    public ListaEstudantes() {
        this.estudantes = new ArrayList<>();
    }

    public void adicionarEstudante(Estudante e) {
        estudantes.add(e);
    }

    public void removerEstudantePorId(int id) {

        for (int i = 0; i < estudantes.size(); i++) {
            Estudante e = estudantes.get(i);
            if (e.getId() == id) {
                estudantes.remove(i);
                break;
            }
        }
    }

    public Estudante obterEstudantePorIndice(int indice) {
        if (indice >= 0 && indice < estudantes.size()) {
            return estudantes.get(indice);
        }
        return null;
    }

    public List<Estudante> buscarEstudantesPorNome(String substring) {
        List<Estudante> resultado = new ArrayList<>();
        for (Estudante e : estudantes) {
            if (e.getNome().toLowerCase().contains(substring.toLowerCase())) {
                resultado.add(e);
            }
        }
        return resultado;
    }

    public void ordenarEstudantesPorNome() {
        Collections.sort(estudantes);
    }

    public List<Estudante> getLista() {
        return estudantes;
    }
}