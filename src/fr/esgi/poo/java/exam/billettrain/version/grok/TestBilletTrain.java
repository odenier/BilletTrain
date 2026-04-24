package fr.esgi.poo.java.exam.billettrain.version.grok;

/*
Utilisation d'une IA pour répondre au sujet ci-dessous (envoyé tel quel dans son prompt)

IA utilisée : xAI/Grok 4.1 Fast
Date : 18/04/2026
Utilisation via : https://comparia.beta.gouv.fr/
*/

public class TestBilletTrain {
    public static void main(String[] args) {
        // Constructeur naturel
        BilletTrain billet1 = new BilletTrain("Paris", "Lyon", true, 100.0, 234);
        System.out.println(billet1); // AR, prix=100.0, place=234

        // Constructeur avec hasard
        BilletTrain billet2 = new BilletTrain("Marseille", "Nice");
        System.out.println(billet2); // Simple, prix=50.0, place aléatoire

        // Basculer type
        billet1.basculerType();
        System.out.println(billet1); // Devient Simple, prix=50.0

        // Modifier place
        billet1.setPlace(5, 12);
        System.out.println("Nouvelle place: " + billet1.getNumVoiture() + billet1.getNumSiege());
    }
}