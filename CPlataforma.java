
import edu.epromero.util.Imagen;
import edu.epromero.util.LienzoStd;
import edu.epromero.util.StdIn;
import java.awt.Color;
import edu.epromero.util.StdRandom;

/**
 *
 * @author kenne
 */
public class CPlataforma extends CElementoGrafico 
{

    public boolean siHayColision;
    //Le indica donde aparecer a la plataforma inicial, la que necesitamos para que el jugador tenga tiempo de reaccionar
    public CPlataforma()
    {
        setColumna(0);
        setRenglon(-40); 
    }
    //El contructor para las plataformas verdes que se generan con valores aleatorios
    public CPlataforma (double columna, double renglon)
    {
        setColumna(columna);
        setRenglon(renglon);
    }
    //Metodo para que las plataformas se pinte en pantalla, quita el color de fondo y determina el area del de las plataformas
    @Override
    public void pintar() 
    {
        
        //Pinta la plataforma verde
        setSprite("C:\\Users\\kenne\\OneDrive\\Escritorio\\PROGRAMACION ORIENTADA A OBJETOS\\Entregar\\src\\RampaVerde1.png");
        Imagen img = new Imagen(getSprite());
        img.ponColorTransparente(new Color(255,255,255));
        LienzoStd.dibujo(getColumna(),getRenglon(), img);
        //Indica las dimensiones de la plataforma verde
        setAltoArriba(Renglon+4);
        setAltoAbajo(Renglon-2);
        setAnchoDerecha(Columna+10);
        setAnchoIzquierda(Columna-6);
    }
  
    //Este metodo no lo usa porque no se mueve, pero posteriormente se lo hereda a la plataforma azul
    @Override
    public void mover(){}   
    
    //Determina si existe colision entre el Heroe y la platafromas verde 
    public boolean hayColision(CHeroe genial)
    {
        //Inicializa la variable siHay colision con false, porque aun no hay colision 
        siHayColision = false;
        //Detecta la colision
          siHayColision= (genial.getAltoAbajo() <= this.getAltoArriba()&&
               genial.getAltoAbajo()>=this.getAltoAbajo()&&
               genial.getColumna() <=this.getAnchoDerecha()&&
               genial.getColumna()>= this.getAnchoIzquierda());
                 
        return isSiHayColision();
    }
    
    //Baja las plataformas 10 renglones 
    public void bajarPlataformas()
    {
      setRenglon(getRenglon()-10);
        //Hace que cuando haya colision la plataforma baje 10 renglones   
    }

    //Getter del atributo siHayColsion
    /**
     * @return the siHayColision
     */
    public boolean isSiHayColision() {
        return siHayColision;
    }
    
}


    
