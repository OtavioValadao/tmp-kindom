package raceConditionSingleton;

public class ConfiguracaoJogo {

    private static ConfiguracaoJogo instanciaUnica;

    private int volume;
    private String dificuldade;
    private String idioma;

    private ConfiguracaoJogo() {
        this.volume = 100;
        this.dificuldade = "Normal";
        this.idioma = "PT-BR";
        System.out.println("🎮 Configuração criada!");
    }

    // 🔒 synchronized = apenas UMA thread por vez pode entrar aqui
    public static synchronized ConfiguracaoJogo getInstance() {
        if (instanciaUnica == null) {
            instanciaUnica = new ConfiguracaoJogo();
        }
        return instanciaUnica;

        /*
        Thread A: [ENTRA] synchronized → if (null) → cria → [SAI]
        Thread B: [ESPERA synchronized...] → if (null == false) → retorna mesma instância
        Thread C: [ESPERA synchronized...] → if (null == false) → retorna mesma instância
         */
    }

    // Getters e Setters...
    public int getVolume() { return volume; }
    public void setVolume(int volume) { this.volume = volume; }
}