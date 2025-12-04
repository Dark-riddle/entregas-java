public class SalaTradicional extends Reserva {
    
    private int  DuracionMin;
   
    public SalaTradicional(String Codigo, String nombrePelicula,double costoBase,int  DuracionMin){
        super (Codigo,nombrePelicula,costoBase);
        this.DuracionMin=DuracionMin;
    }

    @Override
    public String obtenerDetalles(){
        return super.obtenerDetalles()+"DuracionMin: "+ DuracionMin;
    }
}