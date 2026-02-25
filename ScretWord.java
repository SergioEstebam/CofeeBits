import java.util.Random;

public class ScretWord {
    private String originalWord;
    private char[] progress;

    public ScretWord() {

        String[] dictionary = {"JAVA", "COMPUTER", "ALGORITHM", "VARIABLE", "BOOLEAN", "DATABASE", "FRONTEND"};
        Random random = new Random();
        
        this.originalWord = dictionary[random.nextInt(dictionary.length)];
        this.progress = new char[originalWord.length()];
        
       
        for (int i = 0; i < progress.length; i++) {
            progress[i] = '_';
        }
    }

    public boolean tryLetter(char letter) {
        boolean found = false;
        char upperLetter = Character.toUpperCase(letter);

        for (int i = 0; i < originalWord.length(); i++) {
            if (originalWord.charAt(i) == upperLetter) {
                progress[i] = upperLetter;
                found = true;
            }
        }
        return found;
    }

    public String getVisualProgress() {
     
        return String.valueOf(progress).replace("", " ").trim();
    }

    public boolean isComplete() {
        return originalWord.equals(String.valueOf(progress));
    }

    public String getOriginalWord() {
        return originalWord;
    }
}