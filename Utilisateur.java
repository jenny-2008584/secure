/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package secure;



public class Utilisateur {

    private String identifiant;
    private String motDePasseHash;

    // Constructeur
    public Utilisateur(String identifiant, String motDePasseHash) {
        this.identifiant = identifiant;
        this.motDePasseHash = motDePasseHash;
    }

    // Recuperer l'identifiant
    public String getIdentifiant() {
        return identifiant;
    }

    // Recuperer le mot de passe hache
    public String getMotDePasseHash() {
        return motDePasseHash;
    }
}


