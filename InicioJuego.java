
import edu.epromero.util.Imagen;
import edu.epromero.util.LienzoStd;
import java.awt.Color;



/**
 *
 * @author kenne
 */
public class InicioJuego 
{
    private String sprite;
    private Imagen imagen;
    //Pinta la imagen de portada creada por Kenneth Sanchez
    public void miPintar()
    {
        setSprite("C:\\Users\\kenne\\OneDrive\\Escritorio\\PROGRAMACION ORIENTADA A OBJETOS\\Entregar\\src\\Portada.png");
        Imagen img = new Imagen(getSprite());
        LienzoStd.dibujo(0, 0, img);
    }
    //Setters y getters que se ocupan para obtener la direccion de la imagen 
    /**
     * @return the sprite
     */
    public String getSprite() {
        return sprite;
    }

    /**
     * @param sprite the sprite to set
     */
    public void setSprite(String sprite) {
        this.sprite = sprite;
    }

}