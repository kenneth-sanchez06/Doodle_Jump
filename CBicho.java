
import edu.epromero.util.Imagen;
import edu.epromero.util.LienzoStd;
import edu.epromero.util.StdRandom;
import java.awt.Color;


/**
 *
 * @author kenne
 */
public class CBicho extends CHoyo {
    //Genera a el bicho en la coordenada (-50,50)
        public CBicho()
    {
        setColumna(-50);
        setRenglon(50);
    }
    //Metodo para que el bicho se pinte en pantalla, quita el color de fondo y determina el area del bicho
        @Override
    public void pintar() 
    {
        setSprite("C:\\Users\\kenne\\OneDrive\\Escritorio\\PROGRAMACION ORIENTADA A OBJETOS\\Entregar\\src\\bicho.png");
        Imagen img = new Imagen(getSprite());
        img.ponColorTransparente(new Color(255,255,255));
        LienzoStd.dibujo(getColumna(),getRenglon(), img);
       //Indica las dimensiones de la plataforma verde
        setAltoArriba(Renglon+3);
        setAltoAbajo(Renglon-3);
        setAnchoDerecha(Columna+3);
        setAnchoIzquierda(Columna-3);
    }
    //Determina el movimiento del bicho, dando pasos aleatorios
        @Override
    public void mover()
    {
       setColumna(getColumna()+ StdRandom.uniforme(-3, 3)); 
       setRenglon(getRenglon()+StdRandom.uniforme(-2, 2));
       if (getColumna()>=LienzoStd.pideLimiteXMax())
            {
                setColumna(LienzoStd.pideLimiteXMin()+1);
            }
        if (getColumna()<=LienzoStd.pideLimiteXMin())
            {
                setColumna(LienzoStd.pideLimiteXMax()-1);
            }
        
    }
}
