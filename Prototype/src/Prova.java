import java.util.ArrayList;
import java.util.List;

public class Prova {

    private String titulo;
    private String turma;
    private String data;
    private String versao;
    private List<Questao> questoes;

    public Prova(String titulo, String turma, String data,
                 String versao, List<Questao> questoes) {

        this.titulo = titulo;
        this.turma = turma;
        this.data = data;
        this.versao = versao;
        this.questoes = questoes;
    }
    public Prova copiar () {
        List<Questao> novaLista = new ArrayList<>();
        for (Questao q : questoes) {
            novaLista.add(q.copiar());
        }

        return new Prova(
                titulo,
                turma,
                data,
                versao,
                novaLista
        );
    }

    public void setNome(String titulo) { this.titulo = titulo; }
    public void setTurma(String turma) { this.turma = turma; }
    public void setData(String data) { this.data = data; }
    public void setVersao(String versao) { this.versao = versao; }

    public void addQuestao(Questao q) {
        questoes.add(q);
    }

    public int totalPontos(){

        int soma = 0;

        for (Questao q : questoes) {
            soma += q.getPontos();
        }

        return soma;
    }

    public void substituirQuestao(String id, Questao nova){

        for (int i = 0; i < questoes.size(); i++) {

            if (questoes.get(i).getId().equals(id)) {
                questoes.set(i, nova);
                return;
            }
        }
    }

    public Questao buscar(String id){

        for (Questao q : questoes) {
            if (q.getId().equals(id)) return q;
        }
        return null;
    }

    public void printResumo(){

        System.out.println("\n" + titulo);
        System.out.println("Turma: " + turma);
        System.out.println("Data: " + data);
        System.out.println("Versão: " + versao);
        System.out.println("Total pontos: " + totalPontos());

        for (Questao q : questoes) {
            System.out.println(q);
        }
    }
}