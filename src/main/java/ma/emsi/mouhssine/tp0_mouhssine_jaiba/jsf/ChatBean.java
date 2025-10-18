package ma.emsi.mouhssine.tp0_mouhssine_jaiba.jsf;


import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import java.io.Serializable;

@Named("chatBean")
@ViewScoped
public class ChatBean implements Serializable {

    private String question;
    private String reponse;
    private String conversation = "";
    private String role;
    private boolean roleSet = false;

    // ✅ Getters et Setters
    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getReponse() {
        return reponse;
    }

    public void setReponse(String reponse) {
        this.reponse = reponse;
    }

    public String getConversation() {
        return conversation;
    }

    public void setConversation(String conversation) {
        this.conversation = conversation;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public boolean isRoleSet() {
        return roleSet;
    }

    public void setRoleSet(boolean roleSet) {
        this.roleSet = roleSet;
    }

    // ✅ Méthode appelée quand l'utilisateur clique sur "Envoyer"
    public String envoyer() {
        if (question == null || question.trim().isEmpty()) {
            reponse = "❌ Merci d’écrire une question avant d’envoyer !";
            return null;
        }

        if (!roleSet) {
            roleSet = true; // Une fois choisi, le rôle ne peut plus changer
        }

        // Petit traitement simulé : inverser la casse du texte
        String traitement = question.equals(question.toUpperCase()) ?
                question.toLowerCase() : question.toUpperCase();

        reponse = "|| " + role + " : " + traitement + " ||";

        // Ajouter à la conversation
        conversation += "\n👤 Vous : " + question + "\n🤖 " + reponse + "\n";

        // Effacer la question (champ vidé sur la page)
        question = "";

        return null; // Rester sur la même page
    }

    // ✅ Méthode pour recommencer un nouveau chat
    public String nouveauChat() {
        question = "";
        reponse = "";
        conversation = "";
        role = "";
        roleSet = false;
        return "index.xhtml?faces-redirect=true"; // recharge la page
    }
}
