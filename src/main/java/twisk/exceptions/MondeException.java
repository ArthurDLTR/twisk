package twisk.exceptions;

import twisk.monde.Monde;

public class MondeException extends Exception{
    /**
     * Exception liée à la constitution du monde
     * @param message une chaîne de caractère à afficher sur la sortie standard
     */
    public MondeException(String message){super(message);}
}
