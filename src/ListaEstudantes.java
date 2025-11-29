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

    public void ordenarEstudantesPorNome() {
        Collections.sort(estudantes);
    }

    public List<Estudante> getLista() {
        return estudantes;
    }
}