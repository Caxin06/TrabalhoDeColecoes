import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        ListaEstudantes listaEstudantes = new ListaEstudantes();
        CadastroDisciplinas cadastroDisciplinas = new CadastroDisciplinas();
        HistoricoNotas historico = new HistoricoNotas();

        listaEstudantes.adicionarEstudante(new Estudante(1, "Ana"));
        listaEstudantes.adicionarEstudante(new Estudante(2, "Bruno"));
        listaEstudantes.adicionarEstudante(new Estudante(3, "Carla"));
        listaEstudantes.adicionarEstudante(new Estudante(4, "Diego"));
        listaEstudantes.adicionarEstudante(new Estudante(5, "Elisa"));

        List<Estudante> ordemCadastro = new ArrayList<>(listaEstudantes.getLista());

        Disciplina[] discData = {
                new Disciplina("MAT101", "Matemática"),
                new Disciplina("PRG201", "Programação"),
                new Disciplina("BD301", "Banco de Dados"),
                new Disciplina("EDF110", "Educação Física"),
                new Disciplina("MAT101", "Matemática (Duplicada)")
        };

        historico.adicionarMatricula(1, "MAT101", 8.5);
        historico.adicionarMatricula(1, "PRG201", 9.0);
        historico.adicionarMatricula(2, "PRG201", 7.0);
        historico.adicionarMatricula(2, "MAT101", 5.0);
        historico.adicionarMatricula(3, "BD301", 6.5);
        historico.adicionarMatricula(3, "MAT101", 7.5);
        historico.adicionarMatricula(4, "PRG201", 8.0);
        historico.adicionarMatricula(5, "EDF110", 10.0);


        System.out.println("== Lista de Estudantes (ordem de cadastro) ==");
        for (Estudante e : ordemCadastro) {
            System.out.println(e);
        }

        System.out.println("\n== Lista de Estudantes (ordenada) ==");
        listaEstudantes.ordenarEstudantesPorNome();
        List<String> nomesOrdenados = new ArrayList<>();
        for (Estudante e : listaEstudantes.getLista()) {
            nomesOrdenados.add(e.getNome());
        }
        System.out.println(String.join(", ", nomesOrdenados));

        System.out.println("\n== Disciplinas (inserção) ==");
        List<String> codigosDisc = new ArrayList<>();
        List<String> duplicatas = new ArrayList<>();

        for (Disciplina d : discData) {
            if (cadastroDisciplinas.adicionarDisciplina(d)) {
                codigosDisc.add(d.getCodigo());
            } else {
                duplicatas.add(d.getCodigo());
            }
        }
        System.out.println(String.join(", ", codigosDisc));

        System.out.println("\n== Duplicatas detectadas na importação ==");
        if (duplicatas.isEmpty()) {
            System.out.println("(nenhuma)");
        } else {
            System.out.println(String.join(", ", duplicatas));
        }

        System.out.println("\n== Matrículas ==");
        for (Estudante e : listaEstudantes.getLista()) {
            List<Matricula> mats = historico.obterMatriculas(e.getId());
            double media = historico.mediaDoEstudante(e.getId());

            System.out.print(e.getNome() + ": ");
            List<String> matStr = new ArrayList<>();
            for (Matricula m : mats) {
                matStr.add(m.toString());
            }
            String mediaFormatada = (media % 1 == 0) ? String.format("%.1f", media) : String.format("%.2f", media);
            System.out.println(String.join(", ", matStr) + "  Média: " + mediaFormatada.replace(',', '.'));
        }

        System.out.println("\n== Médias por Disciplina ==");
        for (Disciplina d : cadastroDisciplinas.obterTodasDisciplinas()) {
            double mediaDisc = historico.mediaDaDisciplina(d.getCodigo());
            System.out.println(d.getCodigo() + ": " + String.format("%.1f", mediaDisc).replace(',', '.'));
        }

        System.out.println("\n== Top 3 alunos por média ==");
        List<String> top3 = historico.topNEstudantesPorMedia(3, listaEstudantes.getLista());
        for (int i = 0; i < top3.size(); i++) {
            System.out.println((i + 1) + ") " + top3.get(i).replace(',', '.'));
        }

        System.out.println("\n== Alunos com média >= 8.0 ==");
        List<String> alunosBons = new ArrayList<>();
        for (Estudante e : listaEstudantes.getLista()) {
            if (historico.mediaDoEstudante(e.getId()) >= 8.0) {
                alunosBons.add(e.getNome());
            }
        }
        System.out.println(String.join(", ", alunosBons));

        System.out.println("\n== Disciplinas com média < 6.0 ==");
        List<String> discRuins = new ArrayList<>();
        for (Disciplina d : cadastroDisciplinas.obterTodasDisciplinas()) {
            double m = historico.mediaDaDisciplina(d.getCodigo());
            if (m < 6.0 && m > 0) {
                discRuins.add(d.getCodigo());
            }
        }
        if (discRuins.isEmpty()) {
            System.out.println("(nenhuma)");
        } else {
            System.out.println(String.join(", ", discRuins));
        }
    }
}
