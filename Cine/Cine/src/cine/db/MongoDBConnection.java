package cine.db;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

/**
 * Singleton para la conexión a MongoDB.
 * Asegura una única instancia de conexión durante toda la aplicación.
 */
public class MongoDBConnection {

    // === CONFIGURACIÓN ===
    private static final String URI      = "mongodb://localhost:27017";
    private static final String DB_NAME  = "multicine_db";

    private static MongoClient   client;
    private static MongoDatabase database;

    /** Obtiene (o crea) la conexión a MongoDB. */
    public static MongoDatabase getDatabase() {
        if (client == null) {
            try {
                client   = MongoClients.create(URI);
                database = client.getDatabase(DB_NAME);
                System.out.println("✅ Conectado a MongoDB: " + DB_NAME);
            } catch (Exception e) {
                System.err.println("❌ Error conectando a MongoDB: " + e.getMessage());
                throw new RuntimeException("No se pudo conectar a MongoDB", e);
            }
        }
        return database;
    }

    /** Cierra la conexión al terminar la aplicación. */
    public static void close() {
        if (client != null) {
            client.close();
            client   = null;
            database = null;
            System.out.println("🔌 Conexión MongoDB cerrada.");
        }
    }
}