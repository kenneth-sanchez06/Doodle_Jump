
import edu.epromero.util.Imagen;
import edu.epromero.util.LienzoStd;
/**
 *
 * @author kenne
 */
public abstract class CElementoGrafico 
{

    protected double Renglon;
    protected double Columna; 
    protected String sprite;
    protected Imagen imagen;
    protected double anchoDerecha;
    protected double anchoIzquierda;
    protected double altoArriba;
    protected double altoAbajo;
    public final int DERECHA = 1;
    public final int ARRIBA = 4;
    public final int IZQUIERDA = -1;
    public final int ABAJO = -4;
    public final int NEUTRO = 0;
    public  int ALTURA = (int)(LienzoStd.pideLimiteYMax()/3)*2;
    
    //El constructor llama a el metodo reiniciar 
    CElementoGrafico()
    {
        reiniciar();
    }
    //regresa el valor de la columna y el renglon a cero para que se le asignen nuevos valores
    public void reiniciar()
    {
        Renglon=0;
        Columna=0;
    }
    //Setters y getters que se ocupan 
    /**
     * @return the Renglon
     */
    public double getRenglon() 
    {
        return Renglon;
    }

    /**
     * @param Renglon the Renglon to set
     */
    public void setRenglon(double Renglon) 
    {
        this.Renglon = Renglon;
    }

    /**
     * @return the Columna
     */
    public double getColumna() 
    {
        return Columna;
    }

    /**
     * @param Columna the Columna to set
     */
    public void setColumna(double Columna) 
    {
        this.Columna = Columna;
    }

    /**
     * @return the sprite
     */
    public String getSprite() 
    {
        return sprite;
    }

    /**
     * @param sprite the sprite to set
     */
    public void setSprite(String sprite) 
    {
        this.sprite = sprite;
    }
        /**
     * @return the anchoDerecha
     */
    public double getAnchoDerecha() 
    {
        return anchoDerecha;
    }

    /**
     * @param anchoDerecha the anchoDerecha to set
     */
    public void setAnchoDerecha(double anchoDerecha) 
    {
        this.anchoDerecha = anchoDerecha;
    }

    /**
     * @return the anchoIzquierda
     */
    public double getAnchoIzquierda() 
    {
        return anchoIzquierda;
    }

    /**
     * @param anchoIzquierda the anchoIzquierda to set
     */
    public void setAnchoIzquierda(double anchoIzquierda) 
    {
        this.anchoIzquierda = anchoIzquierda;
    }

    /**
     * @return the altoArriba
     */
    public double getAltoArriba() 
    {
        return altoArriba;
    }

    /**
     * @param altoArriba the altoArriba to set
     */
    public void setAltoArriba(double altoArriba) 
    {
        this.altoArriba = altoArriba;
    }

    /**
     * @return the altoAbajo
     */
    public double getAltoAbajo() 
    {
        return altoAbajo;
    }

    /**
     * @param altoAbajo the altoAbajo to set
     */
    public void setAltoAbajo(double altoAbajo) 
    {
        this.altoAbajo = altoAbajo;
    }

    //Metodos abstractos porque las generaciones que heredan de CElementoGrafico los necesitan
    public abstract void pintar();
    public abstract void mover();
    

}
