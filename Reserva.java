public class Reserva{
private String Codigo;
private String nombrePelicula;
private double costoBase;

public Reserva(String Codigo, String nombrePelicula, double costoBase){
    this.Codigo = Codigo;
    this.nombrePelicula = nombrePelicula;
    this.costoBase = costoBase;
}


public String getnombrePelicula(){
    return nombrePelicula;
}

public void setNombrePelicula(String nombrePelicula) {
this.nombrePelicula = nombrePelicula;
}
public Double getCostoBase(){
    return costoBase;
}

public void setcostoBase(double costoBase) {
this.costoBase = costoBase;
}
public String obtenerDetalles() {
        return "ID: " + Codigo + " | Pelicula: " + nombrePelicula + " | Precio: $" + String.format("%.0f", costoBase);
    }
}
