import java.util.List;

public class Main {

    public static void main(String[] args) {

        Prova template = new Prova(
                "Prova SQL - Template",
                "TEMPLATE",
                "2026-03-10",
                "BASE",
                List.of(
                        new Questao("Q1","SELECT",3),
                        new Questao("Q2","JOIN",3),
                        new Questao("Q3","GROUP BY",4)
                )
        );

        template.printResumo();

        Prova p1 = template.copiar();
        p1.setTurma("2o INFO A");
        p1.setData("2026-03-20");
        p1.setVersao("V1");

        p1.substituirQuestao(
                "Q2",
                new Questao("Q2","SELECT com WHERE",3)
        );

        p1.printResumo();

        Prova p2 = template.copiar();
        p2.setTurma("2o INFO B");
        p2.setData("2026-03-21");
        p2.setVersao("V1");

        p2.buscar("Q3").setPontos(5);

        p2.printResumo();

        p1.buscar("Q1").setEnunciado("ALTERADO NA PROVA A");

        System.out.println("\nTEMPLATE NOVAMENTE:");
        template.printResumo();
    }
}