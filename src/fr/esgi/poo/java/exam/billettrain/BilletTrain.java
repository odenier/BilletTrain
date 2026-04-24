package fr.esgi.poo.java.exam.billettrain;

import java.util.Random;

/*
 * Coder une classe BilletTrain qui permet de modéliser un billet de train pour une personne unique selon les caractéristiques suivantes :
 * - Une ville de départ,
 * - une ville d’arrivée,
 * - si le billet est un billet Aller simple ou Aller-Retour (booléen),
 * - le prix du billet (nombre décimal),
 * - le numéro de la place (nombre entier) (défini par 3 chiffres ABB où A est le numéro (1 à 9) de la voiture et BB le numéro du siège (0 à 99)).
 * Par exemple, la place 234 correspond au siège 34 dans la voiture 2.
 *
 * Déclaration classe + attributs = [1pt]
 */
public class BilletTrain {
    private static final int VOITURE_MIN = 1;
    private static final int VOITURE_MAX = 9;
    private static final int SIEGE_MIN = 0;
    private static final int SIEGE_MAX = 99;
    private static final int VOITURE_MULTIPLIER = 100;

    private final String villeDepart;
    private final String villeArrivee;
    private boolean isAllerSimple;
    private double prix;
    private int place;


    /* le constructeur naturel [1pt] */
    public BilletTrain(final String villeDepart, final String villeArrivee, final boolean isAllerSimple, final double prix, final int place) {
        // Un + : checker les paramètres avant l'affectation
        this.villeDepart = villeDepart;
        this.villeArrivee = villeArrivee;
        this.isAllerSimple = isAllerSimple;
        this.prix = prix;
        this.place = place;
    }

    /* un constructeur avec la ville de départ et d’arrivée et le numéro de siège choisi au hasard
    (bonus: réutilisation du constructeur naturel en choisissant à votre convenance les autres valeurs) [2pts] */
    public BilletTrain(final String villeDepart, final String villeArrivee) {
        this(villeDepart, villeArrivee, false, 0.0, randomPlace());
    }

    private static int randomPlace() {
        Random random = new Random();
        int voiture = random.nextInt(VOITURE_MAX) + 1; // 1..9
        int siege = random.nextInt(SIEGE_MAX+1); // 0..99
        return computePlaceNumber(voiture, siege);
    }

    private static int computePlaceNumber(final int voiture, final int siege) {
        return (voiture * VOITURE_MULTIPLIER) + siege;
    }

    /* un getter pour la nature du billet (Aller simple ou Aller-Retour) [0.5pt] */
    public boolean isAllerSimple() {
        return isAllerSimple;
    }

    /* un getter pour le prix [0.5pt] */
    public double getPrix() {
        return prix;
    }

    /* une méthode pour modifier le numéro de la place avec 2 paramètres : numéro voiture et numéro siège [1pt] */
    public void updatePlace(final int voiture, final int siege) {
        if ((voiture >= VOITURE_MIN && voiture <= VOITURE_MAX) && (siege >= SIEGE_MIN && siege <= SIEGE_MAX)) {
            place = computePlaceNumber(voiture, siege);
        }
    }

    /* une méthode pour modifier le numéro de la place avec 2 paramètres : numéro voiture et numéro siège [1pt] */
    public void updatePlace_v2(final int voiture, final int siege) {
        if (voiture < VOITURE_MIN || voiture > VOITURE_MAX)
            throw new IllegalArgumentException("Le numéro de la voiture est incorrect !");
        if (siege < SIEGE_MIN || siege > SIEGE_MAX)
            throw new IllegalArgumentException("Le numéro du siège est incorrect !");

        place = computePlaceNumber(voiture, siege);
    }

    /* méthode pour renvoyer le numéro de la voiture [0.5pt] */
    public int getVoiture() {
        return place / VOITURE_MULTIPLIER;
    }

    /* méthode pour renvoyer le siège [0.5pt] */
    public int getSiege() {
        return place % VOITURE_MULTIPLIER;
    }

    /* une seule méthode pour transformer un billet AR en billet simple et vice versa (ne pas oublier de modifier son prix
    sachant qu’un Aller coûte la moitié du prix d’un AR) [1pt] */
    public void changeTrajet() {
        if (isAllerSimple) { // Devient un AR
            prix *= 2;
        }
        else { // Devient un Aller simple
            prix /= 2;
        }
        isAllerSimple = !isAllerSimple;
    }

    /* A NE PAS FAIRE */
    @Override
    public String toString() {
        return "BilletTrain{" +
                "villeDepart='" + villeDepart + '\'' +
                ", villeArrivee='" + villeArrivee + '\'' +
                ", isAllerSimple=" + isAllerSimple +
                ", prix=" + prix +
                ", place=" + place +
                '}';
    }
}
