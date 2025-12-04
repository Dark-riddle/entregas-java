
public class main {

    public static void main(String[] arg) {

        GestorReserva reserva = new GestorReserva();

        SalaTradicional p1 = new SalaTradicional("p01", "costobase", 1500.0);
        SalaTradicional p2 = new SalaTradicional("p02", "costobase", 1500.0);
        Sala3D b1 = new Sala3D("costoBase", 3000.0, "ValorLentes", 800.0, "Verdadero");
        Sala3D b2 = new Sala3D("costoBase", 3000.0, "ValorLentes", 800.0, "Verdadero");

        Gestor.GestorReserva.agregarItem(p1);
        gestor.GestorReserva.agregarItem(p2);
        gestor.GestorReserva.agregarItem(b1);
        gestor.GestorReserva.agregarItem(b2);

        for (Reserva : Reserva.getLista()) {

            System.out.println(B.obtenerDetalles());
            total += B.getValorLentes();
        }
        System.out.println("Total: $" + total);
    }
}
