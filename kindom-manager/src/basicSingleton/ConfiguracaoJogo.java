package basicSingleton;

/**
 * 🎯 OBJETIVO: Garantir que existe apenas UMA configuração no jogo
 */
public class ConfiguracaoJogo {

    // 1️⃣ Guardar a única instância aqui (estática = compartilhada)
    private static ConfiguracaoJogo instanciaUnica;

    // Configurações do jogo
    private int volume;
    private String dificuldade;
    private String idioma;

    // 2️⃣ Construtor PRIVADO - ninguém pode fazer "new" diretamente!
    private ConfiguracaoJogo() {
        // Valores padrão
        this.volume = 100;
        this.dificuldade = "Normal";
        this.idioma = "PT-BR";
        System.out.println("🎮 Configuração do jogo criada!");
    }

    // 3️⃣ Mét.odo público para obter a instância
    public static ConfiguracaoJogo getInstance() {
        // Se ainda não existe, cria
        if (instanciaUnica == null) {
            instanciaUnica = new ConfiguracaoJogo();
        }
        // Sempre retorna a mesma instância
        return instanciaUnica;
    }

    // Getters e Setters
    public int getVolume() { return volume; }
    public void setVolume(int volume) { this.volume = volume; }

    public String getDificuldade() { return dificuldade; }
    public void setDificuldade(String dificuldade) { this.dificuldade = dificuldade; }

    public String getIdioma() { return idioma; }
    public void setIdioma(String idioma) { this.idioma = idioma; }
}