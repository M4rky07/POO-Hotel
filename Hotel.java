public class Hotel {
    private int quartos;
    private float tamanho;
    private String andar;
    private String servicos;

    // Construtor
    public Hotel(int quartos, float tamanho, String andar, String servicos) {
        this.quartos = quartos;
        this.tamanho = tamanho;
        this.andar = andar;
        this.servicos = servicos;
    }

    // Getters e Setters
    public int getQuartos() {
        return this.quartos;
    }

    public void setQuartos(int quartos) {
        this.quartos = quartos;
    }

    public float getTamanho() {
        return this.tamanho;
    }

    public void setTamanho(float tamanho) {
        this.tamanho = tamanho;
    }

    public String getAndar() {
        return this.andar;
    }

    public void setAndar(String andar) {
        this.andar = andar;
    }

    public String getServicos() {
        return this.servicos;
    }

    public void setServicos(String servicos) {
        this.servicos = servicos;
    }
}
