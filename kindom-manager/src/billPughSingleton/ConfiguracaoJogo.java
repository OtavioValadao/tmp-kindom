package billPughSingleton;

public class ConfiguracaoJogo {

    private int volume;
    private String dificuldade;
    private String idioma;

    // Construtor privado
    private ConfiguracaoJogo() {
        this.volume = 100;
        this.dificuldade = "Normal";
        this.idioma = "PT-BR";
        System.out.println("🎮 Configuração criada!");
    }

    // 🎯 Classe interna estática (Holder)
    // Só é carregada quando getInstance() é chamado (lazy)
    private static class ConfiguracaoHolder {
        private static final ConfiguracaoJogo INSTANCIA = new ConfiguracaoJogo();
    }

    // Retorna a instância do Holder
    // Thread-safe por natureza (JVM garante)
    public static ConfiguracaoJogo getInstance() {
        return ConfiguracaoHolder.INSTANCIA;
    }

    // Getters e Setters
    public int getVolume() { return volume; }
    public void setVolume(int volume) { this.volume = volume; }

    public String getDificuldade() { return dificuldade; }
    public void setDificuldade(String dificuldade) { this.dificuldade = dificuldade; }

    public String getIdioma() { return idioma; }
    public void setIdioma(String idioma) { this.idioma = idioma; }
}