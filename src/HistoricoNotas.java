import java.util.*;

public class HistoricoNotas {
    // Map: Chave (ID do Aluno) -> Valor (Lista de Matrículas)
    private Map<Integer, List<Matricula>> mapaNotas;

    public HistoricoNotas() {
        this.mapaNotas = new HashMap<>();
    }

    public void adicionarMatricula(int idEstudante, String codigoDisciplina, double nota) {
        if (!mapaNotas.containsKey(idEstudante)) {
            mapaNotas.put(idEstudante, new ArrayList<>());
        }
        mapaNotas.get(idEstudante).add(new Matricula(codigoDisciplina, nota));
    }

    public Double obterNota(int idEstudante, String codigoDisciplina) {
        List<Matricula> lista = obterMatriculas(idEstudante);
        for (Matricula m : lista) {
            if (m.getCodigoDisciplina().equalsIgnoreCase(codigoDisciplina)) {
                return m.getNota();
            }
        }
        return null;
    }

    public void removerMatricula(int idEstudante, String codigoDisciplina) {
        if (mapaNotas.containsKey(idEstudante)) {
            List<Matricula> lista = mapaNotas.get(idEstudante);
            for (int i = 0; i < lista.size(); i++) {
                if (lista.get(i).getCodigoDisciplina().equalsIgnoreCase(codigoDisciplina)) {
                    lista.remove(i);
                    break;
                }
            }
        }
    }

    public List<Matricula> obterMatriculas(int idEstudante) {
        if (mapaNotas.containsKey(idEstudante)) {
            return mapaNotas.get(idEstudante);
        } else {
            return new ArrayList<>();
        }
    }

    public double mediaDoEstudante(int idEstudante) {
        List<Matricula> matriculas = obterMatriculas(idEstudante);
        if (matriculas.isEmpty()) return 0.0;

        double soma = 0;
        for (Matricula m : matriculas) {
            soma += m.getNota();
        }
        return soma / matriculas.size();
    }

    public double mediaDaDisciplina(String codigoDisciplina) {
        double soma = 0;
        int contador = 0;

        for (List<Matricula> lista : mapaNotas.values()) {
            for (Matricula m : lista) {
                if (m.getCodigoDisciplina().equalsIgnoreCase(codigoDisciplina)) {
                    soma += m.getNota();
                    contador++;
                }
            }
        }
        return contador == 0 ? 0.0 : soma / contador;
    }

    public List<String> topNEstudantesPorMedia(int n, List<Estudante> listaEstudantes) {
        List<Estudante> copiaLista = new ArrayList<>(listaEstudantes);

        for (int i = 0; i < copiaLista.size(); i++) {
            for (int j = 0; j < copiaLista.size() - 1; j++) {
                Estudante atual = copiaLista.get(j);
                Estudante proximo = copiaLista.get(j + 1);

                double mediaAtual = mediaDoEstudante(atual.getId());
                double mediaProximo = mediaDoEstudante(proximo.getId());

                if (mediaProximo > mediaAtual) {
                    copiaLista.set(j, proximo);
                    copiaLista.set(j + 1, atual);
                }
            }
        }

        List<String> resultado = new ArrayList<>();
        for (int i = 0; i < copiaLista.size(); i++) {
            if (i >= n) break;
            Estudante e = copiaLista.get(i);
            double media = mediaDoEstudante(e.getId());
            resultado.add(e.getNome() + " - " + String.format("%.1f", media));
        }
        return resultado;
    }
}