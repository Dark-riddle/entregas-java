import java.util.ArrayList;
public class GestorReserva{
       private ArrayList<Reserva> lista = new ArrayList<>();

       public void agregar (Reserva m){
        lista.add (m);
       }
       
       public ArrayList<Reserva> getLista(){

           return lista;
       }
}
