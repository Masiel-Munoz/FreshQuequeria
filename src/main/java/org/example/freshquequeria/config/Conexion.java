package org.example.freshquequeria.config;

import java.io.IOException;//Manejar errores al leer archivos o crear carpetar.
import java.io.InputStream;//Leer el contenido del archivo .sql.
import java.nio.charset.StandardCharsets;//Leer correctamente tildes y eñes (UTF-8).
import java.nio.file.Files;//Crear la la carpeta donde se guarda la BD.
import java.nio.file.Path;//Representar la ruta del archivo en el computador.
import java.sql.Connection;//Representar la conexión activa con la BD.
import java.sql.DriverManager;//Abrir la conexión usando el driver de SQLite.
import java.sql.SQLException;//Manejar los errores que ocurran dentro de la BD.
import java.sql.Statement;//Enviar y ejecutar comandos SQL en la BD.

public class Conexion {//Declara la clase pública para que pueda ser usada desde otra partes del proyecto.

    private final Path archivo;//Guarda la ruta del archivo .db (inmutable una vez creada).

    public Conexion() {//Constructor: se ejecuta al escribir "new Conexion()".
        this.archivo = Path.of("data", "freshquequeria.db").toAbsolutePath();//Define y guarda la ruta.
    }

    public Connection abrir() throws SQLException {//Mét. que abre la BD, lanza un error SQL si algo falla.

        try {
        Path rutaPadre = archivo.toAbsolutePath().getParent(); //toma el camino de la base de datos y remueve el archivo para conseguir el directorio padre
         if (rutaPadre != null) { //verifica la existencia de una ruta padre
            Files.createDirectories(rutaPadre); // Crea la carpeta 'data' (y padres) si no existen.
            }
        } catch (IOException e) { //en caso de un error en la creacion de la carpeta, lanza un error
        throw new SQLException("No se pudo crear la carpeta para la base de datos.", e);
        }
        Connection conexion = DriverManager.getConnection("jdbc:sqlite:" + archivo);//Conecta con el archivo .db, SQLite lo crea si no existe.
        try (Statement sentencia = conexion.createStatement()) {//Crea un ejecutor SQL temporal que al terminar el bloque try se cierra solo.
            sentencia.execute("PRAGMA foreign_keys = ON");//Activa la validación de claves foráneas (en SQLite viene apagadas por defecto).
            sentencia.execute("PRAGMA busy_timeout = 5000");//Configura una espera de hasta 5 seg si la BD está ocupada antes de lanzar un error.
            sentencia.execute("""
                    
                            CREATE TABLE IF NOT EXISTS cliente (
                        rut TEXT PRIMARY KEY,
                        nombre_completo TEXT NOT NULL,
                        telefono TEXT NOT NULL
                        );
                        """);
        } catch (SQLException error) {//Si falla alguna de las 2 configuraciones PRAGMA...
            conexion.close();//cierra la conexión para no dejar memoria ocupada...
            throw error;//y relanza el error hacia el mét. que llamó a abrir().
        }
        return conexion;//Devuelve la conexión abierta y lista para hacer consultas o guardar datos.
    }

    public void inicializar() throws IOException, SQLException {//Mét. principal para preparar la BD al arrancar la app.
        Files.createDirectories(archivo.getParent());//Toma la carpeta data y la crea si no existe.
        ejecutarRecurso("/db/esquema.sql");//Llama al mét. de abajo, pasándole la ruta del script que creará las tablas.
    }

    public void ejecutarRecurso(String rutaRecurso) throws IOException, SQLException {//Mét. que lee y ejecuta el contenido del archivo .sql.
        try (InputStream recurso = Conexion.class.getResourceAsStream(rutaRecurso)) {//Busca el archivo dentro de la ruta proporcionada y lo abre para leerlo y cierra al salir.
            if (recurso == null) {//Si el archivo no fue encontrado...
                throw new IOException("No se encontró el archivo SQL: " + rutaRecurso);//detiene la ejecución con un mensaje sobre el error.
            }

            String sql = new String(recurso.readAllBytes(), StandardCharsets.UTF_8);//Lee el archivo .sql respetando tildes y eñes.

            try (Connection conexion = abrir(); Statement sentencia = conexion.createStatement()) {//Abre una conexion y crea un ejecutor SQL, ambos se cerrarán al terminar.
                conexion.setAutoCommit(false);//Apaga el guardado automático para que las tablas se guarden todas juntas al final o ninguna si hay un error.
                try {
                    for (String instruccion : sql.split(";")) {//Corta el texto del archivo cada vez que se encuentre un punto y coma.
                        if (!instruccion.isBlank()) {//Verificar que el texto no esté en blanco.
                            sentencia.execute(instruccion);//Ejecuta cada sentencia SQL individualmente en la BD.
                        }
                    }
                    conexion.commit();//Confirma y guarda permanentemente todas las tablas creadas en el archivo .db.
                } catch (SQLException error) {//Si alguna sentencia SQL dentro del archivo .db falla...
                    try {
                        conexion.rollback();//...deshace todos los cambios hechos en la operación para no dejar la BD a medias.
                    } catch (SQLException falloRollBack) {//Si hay un error al deshacer los cambios...
                        error.addSuppressed(falloRollBack);//...adjuntará un 2do error dentro del error original para no perder el problema real.
                    }
                    throw error;//Vuelve a lanzar el error original hacia afuera para detener el arranque de la app si la DB falló.
                }
            }
        }
    }
}