
import edu.epromero.util.Imagen;
import edu.epromero.util.LienzoStd;
import edu.epromero.util.StdRandom;
import java.awt.Color;
import java.awt.Font;
/**
 *
 * @author kenne
 */
//Esta clase actua como un controlador, es el que lleva a acabo la reunion de todos los elementos
public class CSaltador 
{
    public boolean muerte;
    private int puntos;
    public final int NUM_PLATAFORMAS=20;
    public final int NUM_CAFES=3;
    public final int NUM_AZUL=2;
    public final int FASE_UNO=200;
    public final int FASE_DOS=400;
    //Crea objetos de las otras clases y declara un arreglo de elementos graficos 
    public CHeroe miHeroe;
    public CHoyo miHoyo;
    public CBicho miBicho;
    public CPlataforma unaSola;
    public CPlataforma plataformaVerde[];
    public CPlataformaCafe laCafe[];
    public CPlataformaAzul laAzul[];
    public CElementoGrafico elemento[];
    //Manda a llamar a el metodo reinicia que genera  nuevas plataformas 
    public CSaltador()
    {   
        reiniciar();
    }
    
    //El metodo que pinta cada uno de los elementos del arreglo con sus diferentes aspectos
    //Y dependiendo de el puntaje de usuario, cambia de etapa
    public void pintar()
    {
        Font fuente = new Font("Monospaced", Font.BOLD, 36);
        LienzoStd.ponFuente(fuente);
        LienzoStd.ponColorLapiz(Color.BLACK);
        LienzoStd.texto((3*LienzoStd.pideLimiteXMax())/5, (4*LienzoStd.pideLimiteYMax())/5, "Puntos totales: " + getPuntos());

        elemento[0].pintar(); // Hoyo
        elemento[NUM_PLATAFORMAS + NUM_CAFES + NUM_AZUL + 3].pintar();
        // ETAPA 1: Solo plataformas verdes (0-99 puntos)
        if(getPuntos() < FASE_UNO) 
        {
            for(int i = 1; i <= NUM_PLATAFORMAS; i++) 
            {
                elemento[NUM_CAFES + i].pintar(); // Plataformas verdes
            }
         }
         // ETAPA 2: Plataformas verdes + cafés (100-199 puntos)
         else if(getPuntos() < FASE_DOS) 
        {
            // Pintar cafés (índices 1 a NUM_CAFES)
            for(int i = 1; i <= NUM_CAFES; i++) 
            {
                elemento[i].pintar();
            }
            // Pintar verdes
            for(int i = 1; i <= NUM_PLATAFORMAS; i++) 
            {
                elemento[NUM_CAFES + i].pintar();
            }
         }
         // ETAPA 3: Todas las plataformas (200+ puntos)
         else 
            {
             // Pintar cafés
                for(int i = 1; i <= NUM_CAFES; i++) 
                {
                 elemento[i].pintar();
                }
                // Pintar verdes
                for(int i = 1; i <= NUM_PLATAFORMAS; i++) 
                {
                    elemento[NUM_CAFES + i].pintar();
                }
                // Pintar azules (índices NUM_CAFES+NUM_PLATAFORMAS+1 a ...)
                for(int i = 1; i <= NUM_AZUL; i++) 
                {
                    elemento[NUM_CAFES + NUM_PLATAFORMAS + i].pintar();
                }
            }
        elemento[NUM_PLATAFORMAS + NUM_CAFES + NUM_AZUL + 1].pintar(); // Bicho
        elemento[NUM_PLATAFORMAS + NUM_CAFES + NUM_AZUL + 2].pintar(); // Héroe
    funciones(); 
    }
      //Le da valores aleatorios a las plataformas verdes
    public void generarPlataformas()
    {
        for (int i =0;i<plataformaVerde.length;i++)
        {
            double x=StdRandom.uniforme(LienzoStd.pideLimiteXMin(), LienzoStd.pideLimiteXMax());
            double y=StdRandom.uniforme(-40, LienzoStd.pideLimiteYMax());
            plataformaVerde[i]=new CPlataforma(x,y);
        }
    }
    // Le da valores aleatorios a las plataformas cafes
    public void generarPlataformaCafe()
    {
         for (int i =0;i<laCafe.length;i++)
        {
        double x=LienzoStd.pideLimiteXMin()+3;
        double y=StdRandom.uniforme(-40, LienzoStd.pideLimiteYMax());
        laCafe[i]=new CPlataformaCafe(x,y);
        }
    }
    // Le da valores aleatorios a las plataformas azules
     public void generarPlataformaAzul()
    {
         for (int i =0;i<laAzul.length;i++)
        {
        double x=StdRandom.uniforme(LienzoStd.pideLimiteXMin(), LienzoStd.pideLimiteXMax());
        double y=StdRandom.uniforme(-40, LienzoStd.pideLimiteYMax());
        laAzul[i]=new CPlataformaAzul(x,y);
        }
    }
    //El metodo que mueve cada uno de los elementos del arreglo con sus diferentes tecnicas
    public void mover()
    {
        for (int i=0; i < elemento.length; i++)
            elemento[i].mover();
    }
    //Metodo que declara nuesvas plataformas de cada tipo, para posteriormente llamar a los metodos generar
    public void reiniciar()
    {
        miHeroe = new CHeroe();
        miHoyo = new CHoyo();
        miBicho = new CBicho();
        unaSola =new CPlataforma();
        // Inicializamos todas las plataformas
        plataformaVerde = new CPlataforma[NUM_PLATAFORMAS];
        laCafe = new CPlataformaCafe[NUM_CAFES];
        laAzul = new CPlataformaAzul[NUM_AZUL];
        setPuntos(0);
        generarPlataformas();
        generarPlataformaCafe();
        generarPlataformaAzul();

        // Creamos el arreglo de elementos con todo
        elemento = new CElementoGrafico[NUM_PLATAFORMAS + NUM_CAFES + NUM_AZUL + 4];

        elemento[0] = miHoyo;
        for(int k = 0; k < laCafe.length; k++) {
            elemento[k + 1] = laCafe[k];
        }
        for(int j = 0; j < plataformaVerde.length; j++) {
            elemento[j + NUM_CAFES + 1] = plataformaVerde[j];
        }
        for(int j = 0; j < laAzul.length; j++) {
            elemento[j + NUM_CAFES + NUM_PLATAFORMAS + 1] = laAzul[j];
        }
        elemento[NUM_PLATAFORMAS + NUM_CAFES + NUM_AZUL + 1] = miBicho; 
        elemento[NUM_PLATAFORMAS + NUM_CAFES + NUM_AZUL + 2] = miHeroe;
        elemento[NUM_PLATAFORMAS + NUM_CAFES + NUM_AZUL + 3] = unaSola;
    }
    //Metodo que detecta si hubo colision con el fondo de la pantalla, con el bicho o el hoyo e indica cuando muere
    public boolean morir()
    {
       muerte=false;
                muerte=getMiHeroe().getAltoAbajo()>=(LienzoStd.pideLimiteYMin()-3)&&
                !(getMiHoyo().hayColision(getMiHeroe()))&&
                !(getMiBicho().hayColision(getMiHeroe()));
        return muerte;
    }
    //Baja todos los elementos cuando hay colision con las plataformas verdes y azules
    public void bajarTodo()
    {
        unaSola.bajarPlataformas();
        miHoyo.bajarPlataformas();
        getMiBicho().bajarPlataformas();
    }
    //Detecta la colision, aumenta los puntos, baja las plataformas, entre mas cosas 
    public void funciones()
    {
         for(int i=0; i<plataformaVerde.length;i++)
        {
            if (plataformaVerde[i].getRenglon()>(LienzoStd.pideLimiteYMin()))
            {
                if (plataformaVerde[i].hayColision(miHeroe)) 
                {
                    setPuntos(puntos+10);
                    //System.out.println(":"+plataformaVerde[i].hayColision(miHeroe));
                    miHeroe.hayRebote(); //Recibe el nuevo valor de componenteY para indicar si sube  
                    miHeroe.ALTURA=(int)plataformaVerde[i].getAltoArriba()+miHeroe.SALTO; //Se asigna un nuevo limite de altura (salto)
                   // inicial.bajarPlataformas();
                    int j; 
                    for(j=0;j<plataformaVerde.length;j++)
                    {
                        plataformaVerde[j].bajarPlataformas();
                    } 
                    for(j=0;j<laCafe.length;j++)
                    {
                        laCafe[j].bajarPlataformas();
                    } 
                    for(j=0;j<laAzul.length;j++)
                    {
                        laAzul[j].bajarPlataformas();
                    }
                   bajarTodo();
                }
            }  

            else {
                plataformaVerde[i].setColumna(StdRandom.uniforme(LienzoStd.pideLimiteXMin(), LienzoStd.pideLimiteXMax()));
                plataformaVerde[i].setRenglon(40);
                }
        }    
        for(int i=0; i<laCafe.length;i++)
        {
            if (laCafe[i].getRenglon()>(LienzoStd.pideLimiteYMin()))
            {
                if (laCafe[i].hayColision(miHeroe))
                {
                    laCafe[i].setBanderaRota(true);
                    laCafe[i].pintar();
                }

            }  
            else
            {
                laCafe[i].setBanderaRota(false);
                laCafe[i].setColumna(StdRandom.uniforme(LienzoStd.pideLimiteXMin(), LienzoStd.pideLimiteXMax()));
                laCafe[i].setRenglon(40);  
            }
        }
        for(int i=0; i<laAzul.length;i++)
        {
            if (laAzul[i].getRenglon()>(LienzoStd.pideLimiteYMin()))
            {
                if (laAzul[i].hayColision(miHeroe))
                {
                setPuntos(puntos+10);
                //System.out.println(":"+plataformaVerde[i].hayColision(miHeroe));
                miHeroe.hayRebote(); //Recibe el nuevo valor de componenteY para indicar si sube  
                miHeroe.ALTURA=(int)laAzul[i].getAltoArriba()+miHeroe.SALTO; //Se asigna un nuevo limite de altura (salto)
                // inicial.bajarPlataformas();
                int j; 
                   for(j=0;j<plataformaVerde.length;j++)
                    {
                        plataformaVerde[j].bajarPlataformas();
                    } 
                    for(j=0;j<laCafe.length;j++)
                    {
                        laCafe[j].bajarPlataformas();
                    }
                    for(j=0;j<laAzul.length;j++)
                    {
                        laAzul[j].bajarPlataformas();
                    }
                  bajarTodo();
                }
            }  
            else
            {
                laAzul[i].setColumna(LienzoStd.pideLimiteXMin()+3);
                laAzul[i].setRenglon(40);  
            }   
        }
        if(unaSola.hayColision(miHeroe))
        {
            
            setPuntos(puntos+10);
            //System.out.println(":"+plataformaVerde[i].hayColision(miHeroe));
            miHeroe.hayRebote(); //Recibe el nuevo valor de componenteY para indicar si sube  
            miHeroe.ALTURA=(int)unaSola.getAltoArriba()+miHeroe.SALTO; //Se asigna un nuevo limite de altura (salto)
            // inicial.bajarPlataformas();
            int j; 
            for(j=0;j<plataformaVerde.length;j++)
            {
                plataformaVerde[j].bajarPlataformas();
            } 
            for(j=0;j<laCafe.length;j++)
            {
                laCafe[j].bajarPlataformas();
            }
            for(j=0;j<laAzul.length;j++)
            {
                laAzul[j].bajarPlataformas();
            }
            bajarTodo();
        }
            
        if (miHoyo.getRenglon()<=(LienzoStd.pideLimiteYMin()))
        {
            miHoyo.setColumna(StdRandom.uniforme(LienzoStd.pideLimiteXMin(), LienzoStd.pideLimiteXMax()));
            miHoyo.setRenglon(50);
        }  
          if (getMiBicho().getRenglon()<=(LienzoStd.pideLimiteYMin()))
        {
            getMiBicho().setColumna(StdRandom.uniforme(LienzoStd.pideLimiteXMin(), LienzoStd.pideLimiteXMax()));
            getMiBicho().setRenglon(50);
        } 
    }
    //Setters y getters que se ocupan 
    /**
     * @param miHeroe the miHeroe to set
     */
    public void setMiHeroe(CHeroe miHeroe)
    {
        this.miHeroe = miHeroe;
    }
    /**
     * @return the miHeroe
     */
    public CHeroe getMiHeroe()
    {
        return miHeroe;
    }
    
    /**
     * @return the puntos
     */
    public int getPuntos() {
        return puntos;
    }

    /**
     * @param puntos the puntos to set
     */
    public void setPuntos(int puntos) {
        this.puntos = puntos;
    }

    /**
     * @return the miHoyo
     */
    public CHoyo getMiHoyo() {
        return miHoyo;
    }
        /**
     * @return the miBicho
     */
    public CBicho getMiBicho() {
        return miBicho;
    }
}