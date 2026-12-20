/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package secure;

import java.util.HashMap;
import java.util.Map;

public class GestionUtilisateur {

    // Stockage des utilisateurs
    private Map<String, Utilisateur> utilisateurs;

    // Constructeur
    public GestionUtilisateur() {
        utilisateurs = new HashMap<>();
    }

    // Inscription d'un nouvel utilisateur
    public boolean inscrire(String identifiant, String motDePasse) {

        if (identifiant == null || identifiant.trim().isEmpty()
                || motDePasse == null || motDePasse.isEmpty()) {
            return false;
        }

        if (utilisateurs.containsKey(identifiant)) {
            return false;
        }

        // Hacher le mot de passe avant de l'enregistrer
        String hash = Securite.hacherMotDePasse(motDePasse);

        Utilisateur nouvelUtilisateur =
                new Utilisateur(identifiant, hash);

        utilisateurs.put(identifiant, nouvelUtilisateur);

        return true;
    }

    // Rechercher un utilisateur
    public Utilisateur rechercher(String identifiant) {
        return utilisateurs.get(identifiant);
    }

    // Verifier si un identifiant existe
    public boolean existe(String identifiant) {
        return utilisateurs.containsKey(identifiant);
    }
}

