package cine.model;

import java.io.*;
import java.util.ArrayList;

public class DataManager {
    private static final String ARCHIVO = "peliculas.dat";
    
    public static void guardarPeliculas(ArrayList<Pelicula> peliculas) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO))) {
            oos.writeObject(peliculas);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    @SuppressWarnings("unchecked")
    public static ArrayList<Pelicula> cargarPeliculas() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARCHIVO))) {
            return (ArrayList<Pelicula>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return new ArrayList<>();
        }
    }
}