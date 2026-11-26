import edu.epromero.util.FabricaAudio;
import edu.epromero.util.LienzoStd;
import java.awt.Color;
import java.awt.Font;
import static java.awt.event.KeyEvent.VK_SPACE;
import java.util.logging.Level;
import java.util.logging.Logger;
/**
 *
 * @author kenne
 */
//Clase que ejecuta el programa 
public class CDoodleDlg 
{
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
         //Determina la escala de la pantalla
         LienzoStd.ponTamanioLienzo(1500, 750);
         LienzoStd.ponEscalaX(-80, 80);
         LienzoStd.ponEscalaY(-60, 60);
         //Declaramos un objeto de la clase juego (El controlador)
         CSaltador juego= new CSaltador();
         FinJuego fin=new FinJuego();
         InicioJuego inicio=new InicioJuego();
         
         
    do{
        //Muestra la portada en pantalla mientras no se presione la tecla SPACE
       while (!LienzoStd.fuePulsadaTecla(VK_SPACE)) 
       {
            inicio.miPintar();
            LienzoStd.mostrar(0);
            juego.reiniciar();
       }
       //Indica que el PRograma seguira funcionando hasta que el muñeco muera
       do
        {
            //Muestra y limpia la pantalla durante el ciclo
            LienzoStd.limpia(Color.PINK);
            juego.mover();//Llama a el metodo mover
            juego.pintar();//Llama a el metodo pintar
            LienzoStd.mostrar(0);
            try 
            {
                 Thread.sleep(50);
            } 
            catch (InterruptedException ex) 
                {
                 Logger.getLogger(CDoodleDlg.class.getName()).log(Level.SEVERE, null, ex);
                }   
            
        }    while (juego.morir());
         
    
        try 
            {
                 Thread.sleep(500);
            } 
            catch (InterruptedException ex) 
                {
                 Logger.getLogger(CDoodleDlg.class.getName()).log(Level.SEVERE, null, ex);
                } 
        //Limpia la pantalla y muestra el Game Over
        LienzoStd.limpia(Color.green);
        fin.miPintar();
        if(juego.getMiHoyo().hayColision(juego.getMiHeroe()))
        {
            Font fuente=new Font("Monospaced", Font.TYPE1_FONT, 36);
            LienzoStd.ponFuente(fuente);
            LienzoStd.ponColorLapiz(Color.BLACK);
            LienzoStd.texto(0, (4*LienzoStd.pideLimiteYMax())/5, "Has muerto por tocar un hoyo");
        }
        if(juego.getMiHeroe().getAltoAbajo()<=(LienzoStd.pideLimiteYMin()))
        {
            Font fuente=new Font("Monospaced", Font.TYPE1_FONT, 36);
            LienzoStd.ponFuente(fuente);
            LienzoStd.ponColorLapiz(Color.BLACK);
            LienzoStd.texto(0, (4*LienzoStd.pideLimiteYMax())/5, "Has muerto por llegar al fondo");
        }
        if(juego.getMiBicho().hayColision(juego.getMiHeroe()))
        {
            Font fuente=new Font("Monospaced", Font.TYPE1_FONT, 36);
            LienzoStd.ponFuente(fuente);
            LienzoStd.ponColorLapiz(Color.BLACK);
            LienzoStd.texto(0, (4*LienzoStd.pideLimiteYMax())/5, "Has muerto por tocar un bicho");
        }
        Font fuente=new Font("Monospaced", Font.TYPE1_FONT, 36);
        LienzoStd.ponFuente(fuente);
        LienzoStd.ponColorLapiz(Color.BLACK);
        LienzoStd.texto(0, (3*LienzoStd.pideLimiteYMax())/5, "Puntos totales: " +juego.getPuntos());
        Font gracias=new Font("Monospaced", Font.CENTER_BASELINE, 46);
        LienzoStd.ponFuente(gracias);
        LienzoStd.ponColorLapiz(Color.BLACK);
        LienzoStd.texto(0, (4*LienzoStd.pideLimiteYMin())/5, "GRACIAS POR JUGAR");
        LienzoStd.mostrar(0);
        try 
            {
                 Thread.sleep(3000);
            } 
            catch (InterruptedException ex) 
                {
                 Logger.getLogger(CDoodleDlg.class.getName()).log(Level.SEVERE, null, ex);
                }   
    }while (!LienzoStd.fuePulsadaTecla(VK_SPACE));
    }   
}
