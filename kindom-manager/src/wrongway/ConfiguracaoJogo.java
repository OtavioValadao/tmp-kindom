package wrongway;

public class ConfiguracaoJogo {

    private int volume;
    private String dificuldade;
    private String idioma;

    // ❌ Construtor PÚBLICO - qualquer um pode criar
    public ConfiguracaoJogo() {
        this.volume = 100;
        this.dificuldade = "Normal";
        this.idioma = "PT-BR";
        System.out.println("   [V1] Nova configuração criada");
    }

    public int getVolume() { return volume; }
    public void setVolume(int volume) { this.volume = volume; }

    public String getDificuldade() { return dificuldade; }
    public void setDificuldade(String dificuldade) { this.dificuldade = dificuldade; }

    public String getIdioma() { return idioma; }
    public void setIdioma(String idioma) { this.idioma = idioma; }
}
