
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class Aplicacion {

    private List<Registro> registros;

    public Aplicacion(String ruta) throws IOException {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        registros = Files.lines(Paths.get(ruta))
                .skip(1)
                .map(l -> l.split(","))
                .map(p -> new Registro(p[0], LocalDate.parse(p[1], fmt), Double.parseDouble(p[2])))
                .collect(Collectors.toList());
    }

    public void iniciar() {
        Scanner sc = new Scanner(System.in);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.print("Fecha inicio (dd/MM/yyyy): ");
        LocalDate ini = LocalDate.parse(sc.nextLine(), fmt);
        System.out.print("Fecha fin (dd/MM/yyyy): ");
        LocalDate fin = LocalDate.parse(sc.nextLine(), fmt);

        Map<String, Double> promedios = registros.stream()
                .filter(r -> !r.getFecha().isBefore(ini) && !r.getFecha().isAfter(fin))
                .collect(Collectors.groupingBy(
                        Registro::getCiudad,
                        Collectors.averagingDouble(Registro::getTemperatura)
                ));

        System.out.println("Promedio por ciudad:");
        promedios.forEach((c, t) -> System.out.println(c + ": " + String.format("%.2f", t)));

        System.out.print("Fecha específica (dd/MM/yyyy): ");
        LocalDate fecha = LocalDate.parse(sc.nextLine(), fmt);

        registros.stream()
                .filter(r -> r.getFecha().equals(fecha))
                .max(Comparator.comparingDouble(Registro::getTemperatura))
                .ifPresent(r -> System.out.println("Más calurosa: " + r.getCiudad()));

        registros.stream()
                .filter(r -> r.getFecha().equals(fecha))
                .min(Comparator.comparingDouble(Registro::getTemperatura))
                .ifPresent(r -> System.out.println("Menos calurosa: " + r.getCiudad()));
    }
}
