public class Questao {

    private String id;
    private String enunciado;
    private int pontos;

    public Questao(String id, String enunciado, int pontos) {
        this.id = id;
        this.enunciado = enunciado;
        this.pontos = pontos;
    }

    public Questao copiar(){
        return new Questao(id, enunciado, pontos);
    }

    public String getId() {
        return id;
    }

    public int getPontos() {
        return pontos;
    }

    public void setPontos(int pontos) {
        this.pontos = pontos;
    }

    public void setEnunciado(String enunciado) {
        this.enunciado = enunciado;
    }

    @Override
    public String toString() {
        return id + " (" + pontos + " pts)";
    }
}