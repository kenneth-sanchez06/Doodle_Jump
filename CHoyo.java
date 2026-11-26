
import edu.epromero.util.Imagen;
import edu.epromero.util.LienzoStd;
import edu.epromero.util.StdRandom;
import java.awt.Color;
/**
 *
 * @author kenne
 */
public class CHoyo extends CPlataforma{
    //Constructor que genera un hoyo con una posicion inicial 
    public CHoyo()
    {
        setColumna(50);
        setRenglon(50);
    }
    //Metodo para que el hoyo se pinte en pantalla, quita el color de fondo y determina el area del hoyo 
    public void pintar() 
    {
        setSprite("C:\\Users\\kenne\\OneDrive\\Escritorio\\PROGRAMACION ORIENTADA A OBJETOS\\Entregar\\src\\hoyo1.png");
        Imagen img = new Imagen(getSprite());
        img.ponColorTransparente(new Color(255,255,255));
        LienzoStd.dibujo(getColumna(),getRenglon(), img);
       //Indica las dimensiones de la plataforma verde
        setAltoArriba(Renglon+3);
        setAltoAbajo(Renglon-3);
        setAnchoDerecha(Columna+5);
        setAnchoIzquierda(Columna-3);
    }
    //Determina si hay colision del Heroe con el hoyo
    @Override
     public boolean hayColision(CHeroe genial)
    {
        siHayColision = false;
        //Detecta la colision
          siHayColision=genial.getAltoAbajo() <= this.getAltoArriba()&&
               genial.getAltoArriba()>=this.getAltoAbajo()&&
               genial.getColumna() <=this.getAnchoDerecha()&&
               genial.getColumna()>= this.getAnchoIzquierda();
                 
        return isSiHayColision();
    }
}
