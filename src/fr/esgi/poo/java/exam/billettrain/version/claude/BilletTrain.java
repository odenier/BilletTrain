package fr.esgi.poo.java.exam.billettrain.version.claude;

import java.util.Random;

/*
Utilisation d'une IA pour répondre au sujet ci-dessous (envoyé tel quel dans son prompt)

IA utilisée : Anthropic/Claude 4.6 Sonnet
Date : 18/04/2026
Utilisation via : https://claude.ai/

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

public class BilletTrain {

    // Attributs
    private String villeDepart;
    private String villeArrivee;
    private boolean allerRetour;
    private double prix;
    private int numeroPlace;

    // -------------------------------------------------------
    // 1. Constructeur naturel
    // -------------------------------------------------------
    public BilletTrain(String villeDepart, String villeArrivee,
                       boolean allerRetour, double prix, int numeroPlace) {
        this.villeDepart  = villeDepart;
        this.villeArrivee = villeArrivee;
        this.allerRetour  = allerRetour;
        this.prix         = prix;
        this.numeroPlace  = numeroPlace;
    }

    // -------------------------------------------------------
    // 2. Constructeur avec ville départ/arrivée + place aléatoire
    //    (réutilise le constructeur naturel via this(...))
    // -------------------------------------------------------
    public BilletTrain(String villeDepart, String villeArrivee) {
        this(villeDepart, villeArrivee,
                false,          // aller simple par défaut
                50.0,           // prix par défaut
                genererPlaceAleatoire());
    }

    /** Génère un numéro de place valide de la forme ABB (A ∈ [1-9], BB ∈ [00-99]) */
    private static int genererPlaceAleatoire() {
        Random rand = new Random();
        int voiture = rand.nextInt(9) + 1;   // 1 à 9
        int siege   = rand.nextInt(100);      // 0 à 99
        return voiture * 100 + siege;         // ex : 2*100+34 = 234
    }

    // -------------------------------------------------------
    // 3. Getters : prix et nature du billet
    // -------------------------------------------------------
    public double getPrix() {
        return prix;
    }

    /** Renvoie "Aller-Retour" ou "Aller simple" */
    public String getNatureBillet() {
        return allerRetour ? "Aller-Retour" : "Aller simple";
    }

    // -------------------------------------------------------
    // 4. Modifier le numéro de place (voiture + siège)
    // -------------------------------------------------------
    public void setPlace(int numeroVoiture, int numeroSiege) {
        if (numeroVoiture < 1 || numeroVoiture > 9) {
            throw new IllegalArgumentException("Numéro de voiture invalide (1-9) : " + numeroVoiture);
        }
        if (numeroSiege < 0 || numeroSiege > 99) {
            throw new IllegalArgumentException("Numéro de siège invalide (0-99) : " + numeroSiege);
        }
        this.numeroPlace = numeroVoiture * 100 + numeroSiege;
    }

    // -------------------------------------------------------
    // 5. Getters distincts : numéro de voiture et numéro de siège
    // -------------------------------------------------------
    public int getNumeroVoiture() {
        return numeroPlace / 100;
    }

    public int getNumeroSiege() {
        return numeroPlace % 100;
    }

    // -------------------------------------------------------
    // 6. Basculer AR <-> Aller simple (avec ajustement du prix)
    // -------------------------------------------------------
    public void basculerTypeTrajet() {
        if (allerRetour) {
            // AR  → Aller simple : prix divisé par 2
            allerRetour = false;
            prix = prix / 2.0;
        } else {
            // Aller simple → AR : prix multiplié par 2
            allerRetour = true;
            prix = prix * 2.0;
        }
    }

    // -------------------------------------------------------
    // toString pour affichage pratique
    // -------------------------------------------------------
    @Override
    public String toString() {
        return String.format(
                "BilletTrain { %s → %s | %s | Prix : %.2f€ | Voiture %d, Siège %d (place %d) }",
                villeDepart, villeArrivee, getNatureBillet(),
                prix, getNumeroVoiture(), getNumeroSiege(), numeroPlace
        );
    }

    // -------------------------------------------------------
    // Main de démonstration
    // -------------------------------------------------------
    public static void main(String[] args) {
        // Constructeur naturel
        BilletTrain b1 = new BilletTrain("Paris", "Lyon", true, 120.0, 234);
        System.out.println(b1);

        // Constructeur simplifié (place aléatoire)
        BilletTrain b2 = new BilletTrain("Bordeaux", "Marseille");
        System.out.println(b2);

        // Getters
        System.out.println("Prix b1 : " + b1.getPrix() + "€");
        System.out.println("Nature b1 : " + b1.getNatureBillet());

        // Modifier la place
        b1.setPlace(5, 12);
        System.out.println("Après setPlace(5,12) → " + b1);

        // Voiture et siège
        System.out.println("Voiture : " + b1.getNumeroVoiture() + ", Siège : " + b1.getNumeroSiege());

        // Basculer le type
        b1.basculerTypeTrajet();
        System.out.println("Après bascule → " + b1);
        b1.basculerTypeTrajet();
        System.out.println("Après bascule → " + b1);
    }
}