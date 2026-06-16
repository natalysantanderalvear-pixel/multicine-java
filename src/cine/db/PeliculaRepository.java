package cine.db;

import cine.model.Pelicula;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import org.bson.Document;
import org.bson.types.Binary;
import java.util.ArrayList;
import java.util.List;

/**
 * Repositorio para operaciones CRUD de Películas en MongoDB
 */
public class PeliculaRepository {
    private MongoCollection<Document> collection;
    
    public PeliculaRepository() {
        MongoDatabase db = MongoDBConnection.getDatabase();
        this.collection = db.getCollection("peliculas");
    }
    
    // ✅ Guardar película
    public void guardar(Pelicula pelicula) {
        Document doc = new Document()
            .append("_id", pelicula.getId())
            .append("titulo", pelicula.titulo)
            .append("sinopsis", pelicula.sinopsis)
            .append("genero", pelicula.genero)
            .append("clasificacion", pelicula.clasificacion)
            .append("disponible", pelicula.disponible)
            .append("duracion", pelicula.duracion)
            .append("director", pelicula.director)
            .append("idioma", pelicula.idioma)
            .append("imagenBinaria", new Binary(pelicula.imagenBinaria != null ? pelicula.imagenBinaria : new byte[0]))
            .append("imageContentType", pelicula.imageContentType);
        
        collection.insertOne(doc);
    }
    
    // ✅ Actualizar película
    public void actualizar(Pelicula pelicula) {
        Document doc = new Document()
            .append("titulo", pelicula.titulo)
            .append("sinopsis", pelicula.sinopsis)
            .append("genero", pelicula.genero)
            .append("clasificacion", pelicula.clasificacion)
            .append("disponible", pelicula.disponible)
            .append("duracion", pelicula.duracion)
            .append("director", pelicula.director)
            .append("idioma", pelicula.idioma)
            .append("imagenBinaria", new Binary(pelicula.imagenBinaria != null ? pelicula.imagenBinaria : new byte[0]))
            .append("imageContentType", pelicula.imageContentType);
        
        collection.updateOne(
            Filters.eq("_id", pelicula.getId()),
            new Document("$set", doc)
        );
    }
    
    // ✅ Obtener todas las películas
    public List<Pelicula> obtenerTodas() {
        List<Pelicula> peliculas = new ArrayList<>();
        for (Document doc : collection.find()) {
            peliculas.add(documentoApelicula(doc));
        }
        return peliculas;
    }
    
    // ✅ Obtener película por ID
    public Pelicula obtenerPorId(String id) {
        Document doc = collection.find(Filters.eq("_id", id)).first();
        return doc != null ? documentoApelicula(doc) : null;
    }
    
    // ✅ Obtener películas por género
    public List<Pelicula> obtenerPorGenero(String genero) {
        List<Pelicula> peliculas = new ArrayList<>();
        for (Document doc : collection.find(Filters.eq("genero", genero))) {
            peliculas.add(documentoApelicula(doc));
        }
        return peliculas;
    }
    
    // ✅ Eliminar película
    public void eliminar(String id) {
        collection.deleteOne(Filters.eq("_id", id));
    }
    
    // ✅ Convertir Document a Pelicula
    private Pelicula documentoApelicula(Document doc) {
        byte[] imagenBytes = new byte[0];
        String contentType = "image/jpeg";
        
        if (doc.containsKey("imagenBinaria")) {
            Binary binary = (Binary) doc.get("imagenBinaria");
            imagenBytes = binary.getData();
        }
        if (doc.containsKey("imageContentType")) {
            contentType = doc.getString("imageContentType");
        }
        
        return new Pelicula(
            doc.getString("_id"),
            doc.getString("titulo"),
            doc.getString("sinopsis"),
            doc.getString("genero"),
            doc.getString("clasificacion"),
            doc.getBoolean("disponible"),
            doc.getString("duracion"),
            doc.getString("director"),
            doc.getString("idioma"),
            imagenBytes,
            contentType
        );
    }
}