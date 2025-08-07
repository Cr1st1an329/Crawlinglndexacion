import java.util.ArrayList;
import java.util.List;

public class Main {

    // Clase que representa un documento con un título, contenido y de dónde viene
    static class Documento {
        String titulo;
        String contenido;
        String fuenteOrigen;

        Documento(String titulo, String contenido, String fuenteOrigen) {
            this.titulo = titulo;
            this.contenido = contenido;
            this.fuenteOrigen = fuenteOrigen;
        }

        public String toString() {
            return titulo + " - " + fuenteOrigen;
        }
    }

    // Interfaz para que todas las fuentes tengan el método obtenerDocumentos
    interface FuenteDatos {
        List<Documento> obtenerDocumentos();
    }

    // Fuente que simula traer documentos desde un archivo
    static class FuenteArchivo implements FuenteDatos {
        public List<Documento> obtenerDocumentos() {
            List<Documento> docs = new ArrayList<>();
            docs.add(new Documento("Manual.txt", "Contenido de archivo", "Archivo"));
            System.out.println("Leyendo documentos desde archivo...");
            return docs;
        }
    }

    // Fuente que simula traer documentos desde internet
    static class FuenteWeb implements FuenteDatos {
        public List<Documento> obtenerDocumentos() {
            List<Documento> docs = new ArrayList<>();
            docs.add(new Documento("Noticia Web", "Contenido web", "Web"));
            System.out.println("Obteniendo documentos desde la web...");
            return docs;
        }
    }

    // Fuente que simula traer documentos desde un Excel
    static class FuenteExcel implements FuenteDatos {
        public List<Documento> obtenerDocumentos() {
            List<Documento> docs = new ArrayList<>();
            docs.add(new Documento("Datos.xlsx", "Contenido de excel", "Excel"));
            System.out.println("Leyendo documentos desde Excel...");
            return docs;
        }
    }

    // Interfaz para mostrar los documentos de diferentes maneras
    interface Salida {
        void mostrar(List<Documento> docs);
    }

    // Muestra los documentos como si fuera una búsqueda (tipo buscador)
    static class SalidaSearchUI implements Salida {
        public void mostrar(List<Documento> docs) {
            System.out.println("Mostrando documentos en Search UI:");
            for (Documento d : docs) {
                System.out.println("- " + d);
            }
        }
    }

    // Muestra los documentos como si fuera un dashboard
    static class SalidaDashboard implements Salida {
        public void mostrar(List<Documento> docs) {
            System.out.println("Mostrando documentos en Dashboard:");
            for (Documento d : docs) {
                System.out.println("* " + d);
            }
        }
    }

    // Clase que simula hacer una búsqueda (pero no es real)
    static class Buscador {
        public List<Documento> buscar(String consulta, List<Documento> todos) {
            System.out.println("Buscando: " + consulta);
            // Solo devuelve los primeros 2 documentos como ejemplo
            return todos.subList(0, Math.min(2, todos.size()));
        }
    }

    public static void main(String[] args) {
        List<Documento> todos = new ArrayList<>();

        // Instanciar las fuentes
        FuenteDatos archivo = new FuenteArchivo();
        FuenteDatos web = new FuenteWeb();
        FuenteDatos excel = new FuenteExcel();

        // Obtener documentos de todas las fuentes
        todos.addAll(archivo.obtenerDocumentos());
        todos.addAll(web.obtenerDocumentos());
        todos.addAll(excel.obtenerDocumentos());

        // Mostrar los documentos en las dos salidas
        Salida salida1 = new SalidaSearchUI();
        Salida salida2 = new SalidaDashboard();

        salida1.mostrar(todos);
        salida2.mostrar(todos);

        // Simular una búsqueda
        Buscador buscador = new Buscador();
        List<Documento> resultados = buscador.buscar("ejemplo", todos);

        System.out.println("Resultados encontrados:");
        for (Documento d : resultados) {
            System.out.println(d);
        }
    }
}
