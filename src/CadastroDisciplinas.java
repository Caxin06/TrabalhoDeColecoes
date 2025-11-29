import java.util.LinkedHashSet;
import java.util.Set;

public class CadastroDisciplinas {
    private Set<Disciplina> disciplinas;

    public CadastroDisciplinas() {
        // LinkedHashSet: Mantém a ordem de inserção (Requisito do PDF)
        this.disciplinas = new LinkedHashSet<>();
    }
}
