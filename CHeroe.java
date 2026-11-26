import edu.epromero.util.Imagen;
import edu.epromero.util.LienzoStd;
import java.awt.Color;
import static java.awt.event.KeyEvent.VK_DOWN;
import static java.awt.event.KeyEvent.VK_LEFT;
import static java.awt.event.KeyEvent.VK_RIGHT;
import static java.awt.event.KeyEvent.VK_UP;

/**
 *
 * @author kenne
 */
public class CHeroe extends CElementoGrafico
{

    public boolean siHayColision;
    public final double ALTURAMAXIMA=(LienzoStd.pideLimiteYMax()/3)*2;
    int SALTO=50;
    public int componenteX;
    public int componenteY;
    //Constructor que llama al metodo reinicia
    public CHeroe()  
    {
        reiniciar();  
    }
     
    //Metodo para que el heroe se pinte en pantalla, quita el color de fondo y determina el area del muñeco 
    @Override
    public void pintar() 
    {
        setSprite("C:\\Users\\kenne\\OneDrive\\Escritorio\\PROGRAMACION ORIENTADA A OBJETOS\\Entregar\\src\\Doodle.png");
        Imagen img = new Imagen(getSprite());
        img.ponColorTransparente(new Color(255,255,255));
        LienzoStd.dibujo(getColumna(),getRenglon(), img);
       //Indica las dimensiones de la plataforma verde
        setAltoArriba(Renglon+11);
        setAltoAbajo(Renglon-11);
        setAnchoDerecha(Columna+10);
        setAnchoIzquierda(Columna-10);
    }
    
    //Metodo que determina el movimiento del Heroe
    @Override
    public void mover() 
    {
        //System.out.println(ALTURA+","+getAltoArriba()+","+LienzoStd.pideLimiteYMax()+LienzoStd.pideLimiteYMin());
        //System.out.println(getAltoArriba()+","+getAnchoDerecha()+","+ALTURA+","+Renglon);
        //Hace que suba y como nota, su movimiento hacia arriba es constante sin movimiento lateral
        setRenglon(Renglon+getComponenteY());
        
        //Detecta que tecla se pulsó
        if (LienzoStd.fuePulsadaTecla(VK_RIGHT))
        {
            //Si la tecla fue la flecha de la derecha, el muñeco avanza a la derecha
            setComponenteX(DERECHA) ;  
            setColumna(Columna+getComponenteX());
        }
       
        if (LienzoStd.fuePulsadaTecla(VK_LEFT))
        {
            //Si la tecla fue la flecha de la izquierda, el muñeco avanza a la izquierda
            setComponenteX(IZQUIERDA); 
            setColumna(Columna+getComponenteX());
        }
       
       //Dice que la altura maxima son 2/3 de pantalla
        //Evalua para que salte solo cierta cantidad de posiciones desde la ultima plataforma usada
        if (getAltoArriba()>=ALTURAMAXIMA)
            {   
                setComponenteY(ABAJO);
            }
        if (getAltoArriba() >=ALTURA)
            {
                setComponenteY(ABAJO);
            }
            //Esto hace que se teletransporte al alcanzar los limites laterales
        if (getColumna()>=LienzoStd.pideLimiteXMax())
            {
                setColumna(LienzoStd.pideLimiteXMin()+1);
            }
        if (getColumna()<=LienzoStd.pideLimiteXMin())
            {
                setColumna(LienzoStd.pideLimiteXMax()-1);
            }
    }
    
    //Es lo que hace que cuando haya rebote, el muñeco comience a subir
    public void hayRebote()
    {
        setComponenteY(ARRIBA);  
    }
    
    //Metodo que hace que tenga un movimiento predeterminado y su punto de origen
     public void reiniciar() {
        setColumna(0);
        setRenglon(0);
        setComponenteX(NEUTRO);
        setComponenteY(ARRIBA);
    }
     //Setters y getters que se ocupan 
    /**
     * @return the componenteX
     */
    public int getComponenteX() {
        return componenteX;
    }

    /**
     * @param componenteX the componenteX to set
     */
    public void setComponenteX(int componenteX) {
        this.componenteX = componenteX;
    }

    /**
     * @return the componenteY
     */
    public int getComponenteY() {
        return componenteY;
    }

    /**
     * @param componenteY the componenteY to set
     */
    public void setComponenteY(int componenteY) {
        this.componenteY = componenteY;
    }
}
