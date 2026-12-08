import java.util.Scanner;
/**
 * Sistema de mensajes para contestadora.
 * Un mensaje guarda un texto y recuerda si ya fue escuchado.
 * @author Galicia Rosas Emanuel Tonahuayoltzin
 * @version 1a edicion
*/
public class Mensaje{
  String mensaje;
  boolean escuchado;

  /**
   * Constructor de un mensaje con parametros.
   * El mensaje se crea como no escuchado.
   * @param mensaje Cadena con el texto del mensaje.
  */
  public Mensaje(String mensaje){
    this.mensaje = mensaje;
    escuchado = false;
  }

  /**
   * Constructor de un mensaje sin parametros.
   * Solicita al usuario por teclado el texto del mensaje.
   * El mensaje se crea como no escuchado
  */
  public Mensaje(){
    Scanner in = new Scanner(System.in);
    System.out.print("\nIntroduce Mensaje --> ");
    mensaje = in.nextLine();
    escuchado = false;
    System.out.println();
  }

  /**
   * Devuelve el texto del mensaje sin marcarlo como escuchado.
   * @return cadena con el texto del mensaje.
  */
  public String obtenerMensaje(){
    return mensaje;
  }

  /**
   * Devuelve el estado de escucha del mensaje.
   * @return true si el mensaje ya fue escuchado, false en otro caso.
  */
  public boolean obtenerEscuchado(){
    return escuchado;
  }

  /**
   * Asigna un nuevo texto al mensaje
   * @param new_mesaje Cadena que se asigna como nuevo texto del mensaje.
  */
  public void cambiarMensaje(String new_mensaje){
    mensaje = new_mensaje;
  }
  
  /**
   * Asigna un nuevo valor al estado de escucha del mensaje.
   * @param new_escuchado Booleano que se asigna como nuevo estado de escucha.
  */
  public void cambiarEscuchado(boolean new_escuchado){
    escuchado = new_escuchado;
  }

  /**
   * Metodo para escuchar el mensaje.
   * Marca el mensaje como escuchado.
   * @return cadena con el texto del mensaje.
  */
  public String escuchar(){
    escuchado = true;
    return mensaje;
  }

  /**
   * Metodo para determinar si el mensaje ya fue escuchado.
   * @return true si el mensaje ya fue escuchado, false en otro caso.
  */
  public boolean fueEscuchado(){
    return escuchado;
  }
}
