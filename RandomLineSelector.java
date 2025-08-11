import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Random;

/**
 * La classe RandomLineSelector permet de sélectionner une ligne aléatoire
 * depuis le fichier texte "ListeDeMots.txt".
 */
public class RandomLineSelector {

    /**
     * Lit le fichier "ListeDeMots.txt" et retourne une ligne aléatoire.
     * 
     * @return Une ligne aléatoire du fichier, ou {@code null} si le fichier est vide
     *         ou en cas d'erreur.
     */
	public static String getLine() {
		String file = "ListeDeMots.txt";
		String RandomLine = null;
		
		try {
			List<String> lines = Files.readAllLines(Paths.get(file));

			if (lines.isEmpty()) {
				System.out.println("Le fichier est vide.");
				return null;
			}

			Random random = new Random();
			int index = random.nextInt(lines.size());

			RandomLine = lines.get(index).trim();

		} catch (IOException e) {
			System.out.println("Erreur lors de la lecture du fichier : " + e.getMessage());
			return null;
		}
		return RandomLine;
	}
}
