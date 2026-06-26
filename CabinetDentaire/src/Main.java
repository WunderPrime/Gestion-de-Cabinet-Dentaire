import service.UtilisateurService;
import ui.MenuPrincipal;

public class Main {

    public static void main(String[] args) {

        // Initialisation des services principaux
        UtilisateurService utilisateurService = new UtilisateurService();

        // Lancement de l'application via le menu principal
        MenuPrincipal menuPrincipal = new MenuPrincipal(utilisateurService);
        menuPrincipal.afficher();
    }
}