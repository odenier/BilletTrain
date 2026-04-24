package fr.esgi.poo.java.exam.billettrain.version.mistral;

import java.util.Random;

/*
Utilisation d'une IA pour répondre au sujet ci-dessous (envoyé tel quel dans son prompt)

IA utilisée : Mistral/Mistral (version améliorée de la classe BilletTrain avec quelques optimisations modernes (Java 17+) et une meilleure gestion des invariants)
Date : 18/04/2026
Utilisation via : https://chat.mistral.ai/chat

----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
Coder une classe BilletTrain qui permet de modéliser un billet de train pour une personne unique selon les caractéristiques suivantes : Une ville de départ, une ville d’arrivée, si le billet est un billet Aller simple ou Aller-Retour (booléen), le prix du billet (nombre décimal), le numéro de la place (nombre entier) (défini par 3 chiffres ABB où A est le numéro (1 à 9) de la voiture et BB le numéro du siège (0 à 99)). Par exemple, la place 234 correspond au siège 34 dans la voiture 2. Coder les opérations suivantes :
1. le constructeur naturel
2. un constructeur avec la ville de départ et d’arrivée et le numéro de siège choisi au hasard (bonus: réutilisation du constructeur naturel en choisissant à votre convenance les autres valeurs)
3. un getter pour le prix et un getter pour la nature du billet (Aller simple ou Aller-Retour)
4. une méthode pour modifier le numéro de la place avec 2 paramètres : numéro voiture et numéro siège
5. deux méthodes pour renvoyer distinctement le numéro de la voiture et du siège
6. une seule méthode pour transformer un billet AR en billet simple et vice versa (ne pas oublier de modifier son prix sachant qu’un Aller coûte la moitié du prix d’un AR)

Peux tu me proposer le code Java correspondant ?
----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

Bilan : OK
 */

import java.util.Random;
import java.util.Objects;

public final class BilletTrain_v3 {
    private final String villeDepart;
    private final String villeArrivee;
    private boolean estAllerRetour;
    private double prix;
    private int numeroPlace; // Format ABB (A:1-9, BB:0-99)

    // 1. Constructeur naturel avec validation
    public BilletTrain_v3(String villeDepart, String villeArrivee,
                       boolean estAllerRetour, double prix, int numeroPlace) {
        this.villeDepart = Objects.requireNonNull(villeDepart, "Ville de départ obligatoire");
        this.villeArrivee = Objects.requireNonNull(villeArrivee, "Ville d'arrivée obligatoire");
        this.estAllerRetour = estAllerRetour;
        setPrix(prix);
        setNumeroPlace(numeroPlace);
    }

    // 2. Constructeur simplifié avec génération aléatoire
    public BilletTrain_v3(String villeDepart, String villeArrivee) {
        this(villeDepart, villeArrivee,
                false, // Aller simple par défaut
                25.0,  // Prix par défaut
                genererNumeroPlaceAleatoire());
    }

    // Validation et normalisation du prix
    private void setPrix(double prix) {
        if (prix <= 0) {
            throw new IllegalArgumentException("Le prix doit être positif");
        }
        this.prix = estAllerRetour ? prix : prix * 2; // Stockage toujours en prix AR
    }

    // Validation du numéro de place
    private void setNumeroPlace(int numeroPlace) {
        if (numeroPlace < 100 || numeroPlace > 999) {
            throw new IllegalArgumentException("Numéro de place invalide (format ABB attendu)");
        }
        this.numeroPlace = numeroPlace;
    }

    // Génération aléatoire sécurisée
    private static int genererNumeroPlaceAleatoire() {
        Random random = new Random();
        return (random.nextInt(9) + 1) * 100 + random.nextInt(100);
    }

    // 3. Getters
    public double getPrix() {
        return estAllerRetour ? prix : prix / 2;
    }

    public String getNatureBillet() {
        return estAllerRetour ? "Aller-Retour" : "Aller simple";
    }

    // 4. Modification de la place
    public void modifierNumeroPlace(int numeroVoiture, int numeroSiege) {
        if (numeroVoiture < 1 || numeroVoiture > 9 || numeroSiege < 0 || numeroSiege > 99) {
            throw new IllegalArgumentException("Numéro de voiture (1-9) ou siège (0-99) invalide");
        }
        this.numeroPlace = numeroVoiture * 100 + numeroSiege;
    }

    // 5. Extracteurs
    public int getNumeroVoiture() {
        return numeroPlace / 100;
    }

    public int getNumeroSiege() {
        return numeroPlace % 100;
    }

    // 6. Transformation du billet
    public void inverserTypeBillet() {
        estAllerRetour = !estAllerRetour;
        // Le prix est toujours stocké comme prix AR, donc pas besoin de recalcul
    }

    @Override
    public String toString() {
        return String.format(
                "Billet %s: %s → %s | %.2f€ | Voiture %d, Siège %02d",
                getNatureBillet(),
                villeDepart,
                villeArrivee,
                getPrix(),
                getNumeroVoiture(),
                getNumeroSiege()
        );
    }

    // Exemple d'utilisation
    public static void main(String[] args) {
        BilletTrain_v3 billet = new BilletTrain_v3("Paris", "Lyon", true, 100.0, 234);
        System.out.println(billet);

        billet.inverserTypeBillet();
        System.out.println("Après transformation: " + billet);

        BilletTrain_v3 billetAleatoire = new BilletTrain_v3("Marseille", "Nice");
        System.out.println(billetAleatoire);
    }
}