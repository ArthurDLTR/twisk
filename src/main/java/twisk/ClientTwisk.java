package twisk;

import twisk.monde.*;
import twisk.outils.ClassLoaderPerso;
import twisk.outils.FabriqueNumero;
import twisk.outils.KitC;
import twisk.simulation.Simulation;

import javax.lang.model.util.SimpleAnnotationValueVisitor6;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;



public class ClientTwisk {


    public static void main(String[] args) {

        System.out.println("Premier Monde");
        Monde monde = new Monde();

        ClassLoaderPerso cl = new ClassLoaderPerso(monde.getClass().getClassLoader());
        Class<?> c;
        try {
            c = cl.loadClass("twisk.simulation.Simulation");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }


        Activite zoo = new Activite("balade au zoo", 3, 1);
        Guichet guichet = new Guichet("accès au toboggan", 2);
        Activite tob = new ActiviteRestreinte("toboggan", 2, 1);

        zoo.ajouterSuccesseur(guichet);
        guichet.ajouterSuccesseur(tob);

        monde.ajouter(zoo, tob, guichet);

        monde.aCommeEntree(zoo);
        monde.aCommeSortie(tob);


        try {
            Object s = c.newInstance();
            Method m = c.getMethod("setNbClients", int.class);
            m.invoke(s, 5);
            m = c.getMethod("simuler", monde.getClass());
            m.invoke(s, monde);
            m=null;
            s=null;
        } catch (InstantiationException e) {
            throw new RuntimeException(e);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (NoSuchMethodException e) {
            throw new RuntimeException(e);
        } catch (InvocationTargetException e) {
            throw new RuntimeException(e);
        }

        cl = null;
        c = null;
        System.gc();

        FabriqueNumero.getInstance().reset();




        System.out.println("Deuxieme Monde");
        Monde monde1 = new Monde();
        ClassLoaderPerso cl1 = new ClassLoaderPerso(monde1.getClass().getClassLoader());
        Class<?> c1;
        try {
            c1 = cl1.loadClass("twisk.simulation.Simulation");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }


        Activite zoo1 = new Activite("balade au zoo", 3, 1);
        Guichet guichet1 = new Guichet("accès au toboggan", 2);
        Activite tob1 = new ActiviteRestreinte("toboggan", 2, 1);
        zoo1.ajouterSuccesseur(guichet1);

        guichet1.ajouterSuccesseur(tob1);

        monde1.ajouter(zoo1, tob1, guichet1);

        monde1.aCommeEntree(zoo1);
        monde1.aCommeSortie(tob1);

        try {
            Object s1 = c1.newInstance();
            Method m1 = c1.getMethod("setNbClients", int.class);

            m1.invoke(s1, 5);

            m1 = c1.getMethod("simuler", monde1.getClass());

            m1.invoke(s1, monde1);

        } catch (InstantiationException e) {
            throw new RuntimeException(e);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (NoSuchMethodException e) {
            throw new RuntimeException(e);
        } catch (InvocationTargetException e) {
            throw new RuntimeException(e);
        }

    }






}









