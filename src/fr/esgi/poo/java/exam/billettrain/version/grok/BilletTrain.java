package fr.esgi.poo.java.exam.billettrain.version.grok;

import java.util.Random;

/*
Utilisation d'une IA pour répondre au sujet ci-dessous (envoyé tel quel dans son prompt)

IA utilisée : xAI/Grok 4.1 Fast
Date : 18/04/2026
Utilisation via : https://comparia.beta.gouv.fr/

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

Bilan : KO la ligne 64 ne compile pas :(
 */

public class BilletTrain {
    private String villeDepart;
    private String villeArrivee;
    private boolean isAllerRetour;
    private double prix;
    private int numPlace;

    /**
     * Constructeur naturel avec tous les paramètres.
     * @param villeDepart Ville de départ
     * @param villeArrivee Ville d'arrivée
     * @param isAllerRetour true pour Aller-Retour, false pour Aller simple
     * @param prix Prix du billet
     * @param numPlace Numéro de place (format ABB, ex: 234)
     */
    public BilletTrain(String villeDepart, String villeArrivee, boolean isAllerRetour, double prix, int numPlace) {
        this.villeDepart = villeDepart;
        this.villeArrivee = villeArrivee;
        this.isAllerRetour = isAllerRetour;
        this.prix = prix;
        this.numPlace = numPlace; // Assume validation externe si nécessaire
    }

    /**
     * Constructeur avec villes et numéro de place au hasard.
     * Réutilise le constructeur naturel avec Aller simple (false), prix=50.0,
     * et numPlace généré aléatoirement (voiture 1-9, siège 00-99).
     * @param villeDepart Ville de départ
     * @param villeArrivee Ville d'arrivée
     */
    public BilletTrain(String villeDepart, String villeArrivee) {
        Random rand = new Random();
        int voiture = 1 + rand.nextInt(9); // 1 à 9
        int siege = rand.nextInt(100);     // 0 à 99
        int numPlaceAleatoire = voiture * 100 + siege;
        // Réutilisation du constructeur naturel (bonus)
//        this(villeDepart, villeArrivee, false, 50.0, numPlaceAleatoire); // BUG !!!!
    }

    /**
     * Getter pour le prix.
     * @return Le prix du billet
     */
    public double getPrix() {
        return prix;
    }

    /**
     * Getter pour la nature du billet.
     * @return "Aller-Retour" ou "Aller simple"
     */
    public String getNature() {
        return isAllerRetour ? "Aller-Retour" : "Aller simple";
    }

    /**
     * Modifie le numéro de la place avec validation.
     * @param numVoiture Numéro de voiture (1-9)
     * @param numSiege Numéro de siège (0-99)
     * @throws IllegalArgumentException Si paramètres invalides
     */
    public void setPlace(int numVoiture, int numSiege) {
        if (numVoiture < 1 || numVoiture > 9) {
            throw new IllegalArgumentException("Numéro de voiture doit être entre 1 et 9");
        }
        if (numSiege < 0 || numSiege > 99) {
            throw new IllegalArgumentException("Numéro de siège doit être entre 0 et 99");
        }
        this.numPlace = numVoiture * 100 + numSiege;
    }

    /**
     * Retourne le numéro de la voiture.
     * @return Numéro de voiture (1-9)
     */
    public int getNumVoiture() {
        return numPlace / 100;
    }

    /**
     * Retourne le numéro du siège.
     * @return Numéro de siège (0-99)
     */
    public int getNumSiege() {
        return numPlace % 100;
    }

    /**
     * Inverse le type de billet (AR ↔ Simple) et ajuste le prix en conséquence.
     * Un Aller simple coûte la moitié d'un Aller-Retour.
     */
    public void basculerType() {
        if (isAllerRetour) {
            // AR → Simple : prix /= 2
            prix /= 2;
        } else {
            // Simple → AR : prix *= 2
            prix *= 2;
        }
        isAllerRetour = !isAllerRetour;
    }

    @Override
    public String toString() {
        return "BilletTrain{" +
                "depart='" + villeDepart + '\'' +
                ", arrivee='" + villeArrivee + '\'' +
                ", nature='" + getNature() + '\'' +
                ", prix=" + prix +
                ", place=" + numPlace +
                ", voiture=" + getNumVoiture() +
                ", siege=" + getNumSiege() +
                '}';
    }
}