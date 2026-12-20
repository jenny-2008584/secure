/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package secure;


public class Authentification {

    private GestionUtilisateur gestion;
    private Utilisateur utilisateurConnecte;

    public Authentification(GestionUtilisateur gestion) {
        this.gestion = gestion;
        this.utilisateurConnecte = null;
    }

    public boolean connecter(String identifiant, String motDePasse) {

        Utilisateur utilisateur = gestion.rechercher(identifiant);

        if (utilisateur != null &&
            Securite.verifierMotDePasse(
                motDePasse,
                utilisateur.getMotDePasseHash())) {

            utilisateurConnecte = utilisateur;
            return true;
        }

        return false;
    }

    public void deconnecter() {
        utilisateurConnecte = null;
    }

    public boolean estConnecte() {
        return utilisateurConnecte != null;
    }

    public Utilisateur getUtilisateurConnecte() {
        return utilisateurConnecte;
    }
}

