public class Sala3D extends Reserva {
    
    private int  ValorLentes;
    
    public Sala3D(String Codigo, String nombrePelicula,double costoBase,int  ValorLentes){
        super (Codigo,nombrePelicula,costoBase);
        this.ValorLentes=ValorLentes;
    }
   
    @Override
    public String obtenerDetalles(){
        return super.obtenerDetalles()+"ValorLentes: "+ ValorLentes;
    }
}