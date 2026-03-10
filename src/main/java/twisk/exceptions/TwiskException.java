package twisk.exceptions;

public class TwiskException extends Exception {
    /**
     * Exception en rapport avec l'application
     * @param message une chaîne de caractère à afficher sur la sortie standard
     */
    public TwiskException(String message){
        super(message);
    }
}
