
import edu.epromero.util.Imagen;
import edu.epromero.util.LienzoStd;
import java.awt.Color;


/**
 *
 * @author kenne
 */
public class CPlataformaAzul extends CPlataforma{
    //Genera plataformas azules desde el lado izquierdo e de la pantalla y con 40 de altura
    public CPlataformaAzul()
    {
        setColumna(LienzoStd.pideLimiteXMin());
        setRenglon(40); 
    }
    //El contructor para las plataformas azules que se generan con valores aleatorios
    public CPlataformaAzul (double columna, double renglon)
    {
        setColumna(columna);
        setRenglon(renglon);
    }
    //Metodo para que las plataformas se pinte en pantalla, quita el color de fondo y determina el area del de las plataformas
    public void pintar() 
    {
        
        //Pinta la plataforma verde
        setSprite("C:\\Users\\kenne\\OneDrive\\Escritorio\\PROGRAMACION ORIENTADA A OBJETOS\\Entregar\\src\\RampaAzul1.png");
        Imagen img = new Imagen(getSprite());
        img.ponColorTransparente(new Color(255,255,255));
        LienzoStd.dibujo(getColumna(),getRenglon(), img);
        //Indica las dimensiones de la plataforma verde
        setAltoArriba(Renglon+4);
        setAltoAbajo(Renglon-2);
        setAnchoDerecha(Columna+8);
        setAnchoIzquierda(Columna-6);
    }
    //Determina el movimiento de la plataforma azul que va de un extremo de la pantalla hasta otro
    @Override
    public void mover()
    {
       setColumna(getColumna() + 0.8);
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
