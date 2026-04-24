package fr.esgi.poo.java.exam.billettrain;

import fr.esgi.poo.java.exam.billettrain.version.grok.TestBilletTrain;

public class Launcher {
    public static void main(String[] args) {

        runMaVersion();
        runClaudeVersion();
        runCopilotVersion();
        runDeepseekVersion();
        runGeminiVersion();
        runGptVersion();
        runGrokVersion();
        runLlamaVersion();
        runmMistralVersion();
    }

    private static void runMaVersion() {
        System.out.println("=== Ma version =================================");

        BilletTrain billetTrain1 = new BilletTrain("A", "B", false, 100, 123);
        BilletTrain billetTrain2 = new BilletTrain("X","Y");

        System.out.println(billetTrain1);
        System.out.println(billetTrain2);

        billetTrain2.changeTrajet();
        System.out.println(billetTrain2);
        billetTrain2.changeTrajet();
        System.out.println(billetTrain2);

        billetTrain2.updatePlace(8, 12);
        System.out.println(billetTrain2);
        billetTrain2.updatePlace(0, 50);
        System.out.println(billetTrain2);
        billetTrain2.updatePlace(3, 123);
        System.out.println(billetTrain2);

        System.out.println("voiture:" + billetTrain2.getVoiture() + " / siege:" + billetTrain2.getSiege());

        System.out.println();
    }

    private static void runClaudeVersion() {
        System.out.println("=== Claude version =================================");

        fr.esgi.poo.java.exam.billettrain.version.claude.BilletTrain.main(new String[]{});

        System.out.println();
    }

    private static void runCopilotVersion() {
        System.out.println("=== Copilot version =================================");

//        fr.esgi.poo.java.exam.billettrain.version.copilot.BilletTrain billetTrain = new fr.esgi.poo.java.exam.billettrain.version.copilot.BilletTrain()

        System.out.println();
    }

    private static void runDeepseekVersion() {
        System.out.println("=== Deepseek version =================================");


        System.out.println();
    }

    private static void runGeminiVersion() {
        System.out.println("=== Gemini version =================================");

        System.out.println();
    }

    private static void runGptVersion() {
        System.out.println("=== Gpt version =================================");


        System.out.println();
    }

    private static void runGrokVersion() {
        System.out.println("=== Grok version =================================");

        TestBilletTrain.main(new String[]{});

        System.out.println();
    }

    private static void runLlamaVersion() {
        System.out.println("=== Llama version =================================");

        fr.esgi.poo.java.exam.billettrain.version.llama.BilletTrain.main(new String[]{});

        System.out.println();
    }

    private static void runmMistralVersion() {
        System.out.println("=== Mistral version =================================");

        fr.esgi.poo.java.exam.billettrain.version.mistral.BilletTrain_v1.main(new String[]{});
        fr.esgi.poo.java.exam.billettrain.version.mistral.BilletTrain_v2.main(new String[]{});
        fr.esgi.poo.java.exam.billettrain.version.mistral.BilletTrain_v3.main(new String[]{});

        System.out.println();
    }
}
