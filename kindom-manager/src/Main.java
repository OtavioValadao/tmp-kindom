

import wrongway.ConfiguracaoJogo;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;


public class Main {

    private static final Set<Integer> instanciasCriadas = Collections.synchronizedSet(new HashSet<>());


    public static void main(String[] args) {

        //wrongWay();

        //basicSingleton();

        //basicSingletonProblem();

        //basicSingletonProblemSolved();

        holderPatternSingleton();

    }

    public static void wrongWay(){
        System.out.println("❌ JEITO ERRADO: Sem Singleton\n");

        // Menu Principal cria sua própria configuração
        System.out.println("📱 Menu Principal:");
        var config1 = new wrongway.ConfiguracaoJogo(); // ❌ new permitido!
        config1.setVolume(80);
        System.out.println("   Volume definido: " + config1.getVolume());
        System.out.println("   HashCode: " + System.identityHashCode(config1));

        // Tela de Batalha cria OUTRA configuração
        System.out.println("\n⚔️  Tela de Batalha:");
        var config2 = new wrongway.ConfiguracaoJogo(); // ❌ Outra instância!
        System.out.println("   Volume obtido: " + config2.getVolume());
        System.out.println("   HashCode: " + System.identityHashCode(config2));

        // Verificação
        System.out.println("\n🔍 Verificação:");
        System.out.println("   config1 == config2? " + (config1 == config2)); // false!
        System.out.println("   Mesma memória? " +
                (System.identityHashCode(config1) == System.identityHashCode(config2))); // false!

        System.out.println("\n💥 PROBLEMA:");
        System.out.println("   - Duas instâncias DIFERENTES criadas");
        System.out.println("   - Volume 80 não foi propagado");
        System.out.println("   - Desperdício de memória");
    }

    public static void basicSingleton(){

        // ❌ TENTANDO fazer do jeito errado (não compila!)
        // ConfiguracaoJogo config = new ConfiguracaoJogo();
        // ERRO DE COMPILAÇÃO: "ConfiguracaoJogo() has private access"

        // ✅ JEITO CORRETO: Use getInstance()
        var config1 = basicSingleton.ConfiguracaoJogo.getInstance();
        config1.setVolume(80);

        var config2 = basicSingleton.ConfiguracaoJogo.getInstance();
        System.out.println("Volume em config2: " + config2.getVolume()); // 80 ✅

        // 🎯 Prova: São a MESMA instância!
        System.out.println("São iguais? " + (config1 == config2)); // true ✅
        System.out.println("HashCode config1: " + System.identityHashCode(config1));
        System.out.println("HashCode config2: " + System.identityHashCode(config2));
        // HashCodes iguais = mesma instância na memória!
    }

    public static void basicSingletonProblem(){
        Runnable tarefa = () -> {
            try {
                Thread.sleep((long) (Math.random() * 10)); // atraso externo
            } catch (InterruptedException e) { }

            var inst = basicSingleton.ConfiguracaoJogo.getInstance();

            int hash = System.identityHashCode(inst);
            instanciasCriadas.add(hash);

            System.out.println(
                    Thread.currentThread().getName() +
                            " -> Instância recebida hash: " + hash
            );
        };

        // Rodar muitas threads simultâneas
        for (int i = 0; i < 100; i++) {
            new Thread(tarefa, "Thread-" + i).start();
        }

        // Dar tempo para todas terminarem (simples para fins didáticos)
        try { Thread.sleep(2000); } catch (InterruptedException e) {}

        if (instanciasCriadas.size() > 1) {
            System.out.println("❌ RACE CONDITION DETECTADA! MAIS DE UMA INSTÂNCIA FOI CRIADA.");
        } else {
            System.out.println("✅ Apenas uma instância (esta execução não gerou race condition — mas pode ocorrer!).");
        }
    }

    // nao performatico
    public static void basicSingletonProblemSolved(){
        Runnable tarefa = () -> {
            try {
                Thread.sleep((long) (Math.random() * 10)); // atraso externo
            } catch (InterruptedException e) { }

            var inst = raceConditionSingleton.ConfiguracaoJogo.getInstance();

            int hash = System.identityHashCode(inst);
            instanciasCriadas.add(hash);

            System.out.println(
                    Thread.currentThread().getName() +
                            " -> Instância recebida hash: " + hash
            );
        };

        // Rodar muitas threads simultâneas
        for (int i = 0; i < 100; i++) {
            new Thread(tarefa, "Thread-" + i).start();
        }

        // Dar tempo para todas terminarem (simples para fins didáticos)
        try { Thread.sleep(2000); } catch (InterruptedException e) {}

        if (instanciasCriadas.size() > 1) {
            System.out.println("❌ RACE CONDITION DETECTADA! MAIS DE UMA INSTÂNCIA FOI CRIADA.");
        } else {
            System.out.println("✅ Apenas uma instância (esta execução não gerou race condition — mas pode ocorrer!).");
        }
    }

    //performatico -  Holder Pattern
    public static void holderPatternSingleton(){
        Runnable tarefa = () -> {
            try {
                // Atraso para embaralhar as threads
                Thread.sleep((long) (Math.random() * 10));
            } catch (InterruptedException e) { }

            var inst = billPughSingleton.ConfiguracaoJogo.getInstance();

            int hash = System.identityHashCode(inst);
            instanciasCriadas.add(hash);

            System.out.println(Thread.currentThread().getName() +
                    " -> Recebeu instância hash: " + hash);
        };

        // Criar 100 threads
        for (int i = 0; i < 100; i++) {
            new Thread(tarefa, "Thread-" + i).start();
        }

        try { Thread.sleep(2000); } catch (InterruptedException e) {}

        System.out.println("\n===========================");
        System.out.println(" INSTÂNCIAS ÚNICAS CRIADAS ");
        System.out.println("===========================");
        for (int hash : instanciasCriadas) {
            System.out.println("Instância hash: " + hash);
        }
        System.out.println("===========================\n");

        if (instanciasCriadas.size() == 1) {
            System.out.println("✅ Bill Pugh funcionando! Somente UMA instância criada.");
        } else {
            System.out.println("❌ Algo deu errado! Mais de uma instância criada.");
        }
    }

}
