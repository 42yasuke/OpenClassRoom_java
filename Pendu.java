import java.util.Set;
import java.util.HashSet;

/**
 * Classe représentant le jeu du Pendu.
 * Permet à un joueur de deviner un mot en entrant des lettres, avec un nombre
 * limité de tentatives.
 */
public class Pendu {
	// Le mot à deviner
	private String wordToGuess;

	// Représentation du mot deviné par le joueur (avec des underscores pour les lettres non trouvées)
	private StringBuilder wordOfPlayer;

	// Ensemble des lettres déjà tentées par le joueur
	private Set<Character> hystoryCharacters;

	// Nombre de tentatives restantes pour le joueur
	private int remainingAttempts;

	/**
	 * Constructeur de la classe Pendu.
	 * Initialise le jeu avec un mot aléatoire, un nombre de tentatives par défaut,
	 * et un historique vide.
	 * 
	 * @throws IllegalStateException si aucun mot n'est disponible pour le jeu.
	 */
	public Pendu() throws IllegalStateException {
		this.wordToGuess = RandomLineSelector.getLine();
		if (this.wordToGuess == null || this.wordToGuess.length() == 0)
			throw new IllegalStateException("Aucun mot disponible pour le jeu");
		this.wordOfPlayer = new StringBuilder("_".repeat(wordToGuess.length()));
		this.remainingAttempts = 10;
		this.hystoryCharacters = new HashSet<>();
	}

	/**
	 * Affiche l'état actuel du jeu : le mot deviné, les lettres déjà tentées, et
	 * les tentatives restantes.
	 */
	private void printGame() {
		System.out.println("Mot à deviner : " + wordOfPlayer);
		System.out.println("Lettres déjà tentées : " + hystoryCharacters);
		System.out.println("Tentatives restantes : " + remainingAttempts);
		System.out.print("Entrez une lettre : ");
	}

	/**
	 * Lit une lettre entrée par le joueur.
	 * Vérifie que l'entrée est valide (une seule lettre alphabétique).
	 * 
	 * @return la lettre entrée par le joueur.
	 */
	private char getInput() {
		while (true) {
			String input = Main.scanner.nextLine().toLowerCase();

			if (input.isEmpty())
				System.out.println("Veuillez entrer une lettre");
			else if (input.length() != 1 || !Character.isLetter(input.charAt(0)))
				System.out.println("Veuillez entrer une seule lettre valide");
			else
				return input.charAt(0);
		}
	}

	/**
	 * Vérifie si le jeu est terminé.
	 * Le jeu se termine si le joueur a épuisé ses tentatives ou s'il a deviné le
	 * mot.
	 * 
	 * @return true si le jeu est terminé, false sinon.
	 */
	private boolean gameIsFinished() {
		if (remainingAttempts <= 0) {
			System.out.println("Vous avez épuisé vos tentatives ! Le mot était : " + wordToGuess);
			return true;
		} else if (wordOfPlayer.toString().equals(wordToGuess)) {
			System.out.println("Félicitations ! Vous avez deviné ! Le mot était : " + wordToGuess + " !");
			return true;
		}
		return false;
	}

	/**
	 * Démarre le jeu du Pendu.
	 * Permet au joueur de deviner des lettres jusqu'à ce que le jeu soit terminé.
	 */
	public void start() {
		while (!gameIsFinished()) {
			printGame();

			char letterOfPlayer = getInput();

			// Si la lettre a déjà été tentée ou n'est pas dans le mot, décrémente les tentatives restantes
			if (hystoryCharacters.contains(letterOfPlayer) ||
					!wordToGuess.contains(String.valueOf(letterOfPlayer))) {
				remainingAttempts--;
			} else {
				// Révèle les positions de la lettre dans le mot
				int index = 0;
				for (char c : wordToGuess.toCharArray()) {
					if (c == letterOfPlayer) {
						wordOfPlayer.setCharAt(index, c);
					}
					index++;
				}
			}
			// Ajoute la lettre à l'historique des lettres tentées
			hystoryCharacters.add(letterOfPlayer);
			Main.clearConsole();
		}
	}

	/**
	 * Retourne une représentation textuelle de l'état actuel du jeu.
	 * 
	 * @return une chaîne de caractères représentant l'état du jeu.
	 */
	@Override
	public String toString() {
		return "Word to guess : " + wordToGuess + "\n" +
				"Word of the player : " + wordOfPlayer + "\n" +
				"List of characters given : " + hystoryCharacters + "\n" +
				"Remaining Attempts : " + remainingAttempts;
	}

	/**
	 * Calcule le code de hachage de l'objet Pendu.
	 * 
	 * @return le code de hachage basé sur les attributs de l'objet.
	 */
	@Override
	public int hashCode() {
		return java.util.Objects.hash(
				this.wordToGuess, 
				this.wordOfPlayer.toString(), 
				this.hystoryCharacters,
				this.remainingAttempts);
	}

	/**
	 * Vérifie si deux objets Pendu sont égaux.
	 * Deux objets sont égaux s'ils ont les mêmes attributs.
	 * 
	 * @param obj l'objet à comparer.
	 * @return true si les objets sont égaux, false sinon.
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null || getClass() != obj.getClass())
			return false;
		Pendu pendu = (Pendu) obj;
		return remainingAttempts == pendu.remainingAttempts &&
				wordToGuess.equals(pendu.wordToGuess) &&
				wordOfPlayer.toString().equals(pendu.wordOfPlayer.toString()) &&
				hystoryCharacters.equals(pendu.hystoryCharacters);
	}
}
