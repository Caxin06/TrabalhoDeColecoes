import java.util.LinkedHashSet;
import java.util.Set;
import java.util.Iterator;

public class CadastroDisciplinas {
    private Set<Disciplina> disciplinas;

    public CadastroDisciplinas() {

        this.disciplinas = new LinkedHashSet<>();
    }

    public boolean adicionarDisciplina(Disciplina d) {
        return disciplinas.add(d);
    }

    public boolean verificarDisciplina(String codigo) {
        for (Disciplina d : disciplinas) {
            if (d.getCodigo().equalsIgnoreCase(codigo)) {
                return true;
            }
        }
        return false;
    }

    public void removerDisciplina(String codigo) {

        Iterator<Disciplina> it = disciplinas.iterator();

        while (it.hasNext()) {
            Disciplina d = it.next();
            if (d.getCodigo().equalsIgnoreCase(codigo)) {
                it.remove();
                break;
            }
        }
    }

    public Set<Disciplina> obterTodasDisciplinas() {
        return disciplinas;
    }
}
