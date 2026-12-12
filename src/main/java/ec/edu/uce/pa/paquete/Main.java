package ec.edu.uce.pa.paquete;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.paquete.vehiculos.application.VehiculoService;
import ec.edu.uce.pa.paquete.vehiculos.domain.model.Vehiculo;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication{

    @Inject
    private VehiculoService vehiculoService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        System.out.println("Hello Quarkus...");
       
        /*
        Vehiculo vehiculo = new Vehiculo();
        vehiculo.setPlaca("PDF-002");
        vehiculo.setMarca("Chevrolet");
        vehiculo.setPrecio(30.000);
        vehiculo.setAñoFabricacion("2005");
        vehiculo.setFechaRegistro(LocalDateTime.now());
        this.vehiculoService.guardar(vehiculo);

        Vehiculo vehiculo2 = new Vehiculo();
        vehiculo2.setPlaca("PDD-003");
        vehiculo2.setMarca("Chevrolet");
        vehiculo2.setPrecio(30.000);
        vehiculo2.setAñoFabricacion("2007");
        vehiculo2.setFechaRegistro(LocalDateTime.now());
        this.vehiculoService.guardar(vehiculo2);

        Optional<Vehiculo> pedd1 = this.vehiculoService.buscarPorId(1);
        if (pedd1.isPresent()) {
            System.out.println("Vehiculo encontrado: " + pedd1.get());
        } else {
            System.out.println("Vehiculo no encontrado...");
        }

        vehiculo.setPrecio(35.000);
        this.vehiculoService.actualizar(vehiculo);
        System.out.println("Vehiculo actualizado: " + vehiculo.getPrecio());

        this.vehiculoService.eliminar(2);
        System.out.println("Vehiculo eliminado...");


        Optional<Vehiculo> pedd2 = this.vehiculoService.buscarByPlaca("PDF-002");
        if (pedd2.isPresent()) {
            System.out.println("Vehiculo encontrado: " + pedd2.get());
        } else {
            System.out.println("Vehiculo no encontrado...");
        }

        List<Vehiculo> pedd3 = this.vehiculoService.buscarPrecioMayor(35.00);
        pedd3.forEach(System.out::println);

        */

        Vehiculo vehiculo = new Vehiculo();
        vehiculo.setPlaca("PDF-002");
        vehiculo.setMarca("Chevrolet");
        vehiculo.setPrecio(30.00);
        vehiculo.setAñoFabricacion("2005");
        vehiculo.setFechaRegistro(LocalDateTime.now());
        this.vehiculoService.guardar(vehiculo);

        Vehiculo vehiculo2 = new Vehiculo();
        vehiculo2.setPlaca("PDD-003");
        vehiculo2.setMarca("Chevrolet");
        vehiculo2.setPrecio(25.00);
        vehiculo2.setAñoFabricacion("2007");
        vehiculo2.setFechaRegistro(LocalDateTime.now());
        this.vehiculoService.guardar(vehiculo2);

        Optional<Vehiculo> pedd1 = this.vehiculoService.buscarPorId(1);
        if (pedd1.isPresent()) {
            System.out.println("Vehiculo encontrado: " + pedd1.get());
        } else {
            System.out.println("Vehiculo no encontrado...");
        }

        vehiculo.setPrecio(35.00);
        this.vehiculoService.actualizar(vehiculo);
        System.out.println("Vehiculo actualizado: " + vehiculo.getPrecio());

        this.vehiculoService.eliminar(1);
        System.out.println("Vehiculo eliminado...");
        return 0;
    }




    
}
