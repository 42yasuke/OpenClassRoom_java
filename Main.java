import java.util.Scanner;

/**
 * Classe principale pour exécuter le jeu du Pendu.
 * Gère l'interaction avec l'utilisateur et le cycle de jeu.
 */
public class Main {
	// Scanner partagé pour lire les entrées utilisateur
	public static Scanner scanner;

	// Indicateur pour déterminer si c'est la première partie ou une partie rejouée
	private static boolean flag = true;

	/**
	 * Efface la console pour une meilleure lisibilité.
	 * Utilise des séquences d'échappement ANSI pour simuler un "nettoyage" de la
	 * console.
	 */
	public static void clearConsole() {
		System.out.print("\033[H\033[2J");
		System.out.flush();
	}

	/**
	 * Demande à l'utilisateur s'il souhaite jouer ou rejouer.
	 * La première fois, le message demande de "jouer", puis de "rejouer" pour les
	 * parties suivantes.
	 * 
	 * @return true si l'utilisateur souhaite jouer/rejouer, false sinon.
	 */
	private static boolean wantToPlay() {
		String play = "rejouer";
		if (flag) {
			play = "jouer";
			flag = false;
		}
		System.out.println("Voulez-vous " + play + " ? (o/n)");
		scanner = new Scanner(System.in);
		String response = scanner.nextLine().trim().toLowerCase();
		return response.equals("o");
	}

	/**
	 * Point d'entrée principal du programme.
	 * Initialise le jeu, gère les exceptions et boucle tant que l'utilisateur
	 * souhaite jouer.
	 * 
	 * @param args arguments de la ligne de commande (non utilisés ici).
	 */
	public static void main(String[] args) {
		// Nettoie la console et affiche un message de bienvenue
		clearConsole();
		System.out.println("Bienvenue dans le jeu du Pendu !");
		System.out.println("Essayez de deviner le mot caché avant d'épuiser vos tentatives.");

		// Boucle principale du jeu
		while (wantToPlay()) {
			try {
				// Crée une nouvelle instance du jeu et le démarre
				Pendu game = new Pendu();
				game.start();
			} catch (IllegalStateException e) {
				// Gère les erreurs si aucun mot n'est disponible pour le jeu
				System.err.println(e.getMessage());
				return;
			}
		}
		scanner.close();
	}
}