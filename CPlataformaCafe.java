
import edu.epromero.util.Imagen;
import edu.epromero.util.LienzoStd;
import java.awt.Color;


/**
 *
 * @author kenne
 */
public class CPlataformaCafe extends CPlataforma{

    public boolean banderaRota;
    //Constructor que inicia una plataforma cafe en el punto (0,0) 
    public CPlataformaCafe()
    {
        setColumna(0);
        setRenglon(0); 
    }
    //El contructor para las plataformas cafes que se generan con valores aleatorios
    public CPlataformaCafe (double columna, double renglon)
    {
        setColumna(columna);
        setRenglon(renglon);
    }
    //Metodo para que las plataformas cafes se pinten en pantalla, quita el color de fondo y determina el area del de las plataformas
      public void pintar() 
    {
        if (!isBanderaRota())
        {
        //Pinta la plataforma verde
        setSprite("C:\\Users\\kenne\\OneDrive\\Escritorio\\PROGRAMACION ORIENTADA A OBJETOS\\Entregar\\src\\RampaCafe1.png");
        Imagen img = new Imagen(getSprite());
        img.ponColorTransparente(new Color(255,255,255));
        LienzoStd.dibujo(getColumna(),getRenglon(), img);
        //Indica las dimensiones de la plataforma verde
        setAltoArriba(Renglon+4);
        setAltoAbajo(Renglon-2);
        setAnchoDerecha(Columna+8);
        setAnchoIzquierda(Columna-6);
        }
        else
        {
        ponRota();     
        }
    }
    //Metodo para que la plataforma rota se pinte en pantalla y quita el color de fondo 
    public void ponRota()
    {
        setSprite("C:\\Users\\kenne\\OneDrive\\Escritorio\\PROGRAMACION ORIENTADA A OBJETOS\\CDoodleDlg\\src\\RampaCafeRota1.png");
        Imagen img = new Imagen(getSprite());
        img.ponColorTransparente(new Color(255,255,255));
        LienzoStd.dibujo(getColumna(),getRenglon(), img);
    }
    //Setters y getters de la bandera para que aparezca rota
    /**
     * @return the banderaRota
     */
    public boolean isBanderaRota() {
        return banderaRota;
    }

    /**
     * @param banderaRota the banderaRota to set
     */
    public void setBanderaRota(boolean banderaRota) {
        this.banderaRota = banderaRota;
    }
}
