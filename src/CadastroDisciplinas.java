import java.util.LinkedHashSet;
import java.util.Set;

public class CadastroDisciplinas {
    private Set<Disciplina> disciplinas;

    public CadastroDisciplinas() {
        this.disciplinas = new LinkedHashSet<>();
    }

    public boolean adicionarDisciplina(Disciplina d) {
        return disciplinas.add(d);
    }

    public Set<Disciplina> obterTodasDisciplinas() {
        return disciplinas;
    }
}
