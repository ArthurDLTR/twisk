package twisk.outils;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;

public class KitC {
    /**
     * Constructeur KitC
     */
    public KitC(){}

    /**
     * Crée un dossier dans /tmp pour éviter de créer un dossier dans les dossiers de l'utilisateur
     */
    public void creerEnvironnement(){
        Path directory = Paths.get("/tmp/twisk");
        try {
            // Création du répertoire main.java.twisk sous /tmp
            // Ne déclenche pas d'erreur si le répertoire existe déjà
            Files.createDirectories(directory);

            // Copie des fichiers programmeC.o et def.h sous /tmp/twisk
            String[] liste = {"programmeC.o", "def.h", "codeNatif.o"};
            for (String nom : liste){
                InputStream src = getClass().getResourceAsStream("/codeC/" + nom);
                Path dest = directory.resolve(nom);
                Files.copy(src, dest, StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Crée un fichier client.c qui contient le parcours du monde à partir du code généré par les différentes étapes du monde
     * @param codeC
     */
    public void creerFichier(String codeC){
        String file = "/tmp/twisk/client.c";
        try {
            File outFile = new File(file);
            Writer writer = new FileWriter(outFile, StandardCharsets.UTF_8);
            BufferedWriter br = new BufferedWriter(writer);
            br.write(codeC);
            br.close();
        } catch (IOException e){
            e.printStackTrace();
        }
    }

    /**
     * Compile en ligne de commande tous les fichiers .c
     */
    public void compiler() {
        ProcessBuilder pb = new ProcessBuilder("gcc", "-Wall", "-ansi",
                "-pedantic", "-fPIC", "-c", "/tmp/twisk/client.c", "-o",
                "/tmp/twisk/client.o");
        try {
            pb.inheritIO().start().waitFor();
        } catch (InterruptedException | IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Construit la bibliothèque libTwisk.so
     */
    public void construireLaBibliotheque(){
        ProcessBuilder pb = new ProcessBuilder("gcc", "-shared", "/tmp/twisk/programmeC.o", "/tmp/twisk/client.o", "/tmp/twisk/codeNatif.o", "-o", "/tmp/twisk/libTwisk.so");
        try {
            pb.inheritIO().start().waitFor();
        } catch (InterruptedException | IOException e){
            e.printStackTrace();
        }
    }
}
