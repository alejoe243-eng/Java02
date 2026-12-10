
package vic;

import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

import com.google.gson.Gson;

public class App {

    public static void main(String[] args) {

        Gson gson = new Gson();

        try (InputStreamReader lector = new InputStreamReader(
                App.class.getResourceAsStream("/productos.json"),
                StandardCharsets.UTF_8)) {

            ProductoBoxeo[] productos =
                gson.fromJson(lector, ProductoBoxeo[].class);

            System.out.println("TIENDA DE BOXEO");
            System.out.println("========================");

            for (ProductoBoxeo producto : productos) {

                System.out.println("ID: " + producto.getId());
                System.out.println("Nombre: " + producto.getNombre());
                System.out.println("Descripcion: " + producto.getDescripcion());
                System.out.println("Precio: $" + producto.getPrecio());
                System.out.println("------------------------");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
