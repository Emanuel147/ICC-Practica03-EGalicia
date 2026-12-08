import java.util.Scanner;
/**
 * Sistema de contestadora telefonica.
 * Almacena una cantidad fija de mensajes, permite agregarlos y escucharlos.
 * @author Galicia Rosas Emanuel Tonahuayoltzin
 * @version 1a edicion
*/
public class Contestadora{
  private Mensaje [] mensajes;
  private int numero_mensajes = 10;

  /** 
   * Constructor de una contestadora sin parametros.
   * La capacidad por defecto es de 10 mensajes.
  */
  public Contestadora(){
    mensajes = new Mensaje[numero_mensajes];
  }

  /**
   * Constructor de una contestadora con capacidad definida.
   * Mientras numero_mensajes no sea positivo, imprime un aviso
   * y se solicita otro valor.
   * @param numero_mensajes Entero positivo con la capacidad de mensajes.
  */
  public Contestadora(int numero_mensajes){
    while (numero_mensajes <= 0){
      System.out.println("El número de mensajes ingresado no es valido, ingrese un numero valido");
      Scanner in = new Scanner(System.in);
      numero_mensajes = in.nextInt();
    }
      this.numero_mensajes = numero_mensajes;
      mensajes = new Mensaje[this.numero_mensajes];
  }

  /**
   * Metodo para agregar un mensaje a la contestadora.
   * El mensaje se guarda en la primera posicion vacia o donde un mensaje fue escuchado
   * Si no hay espacio, imprime "La Contestadora está llena!".
   * @param m Objeto Mensaje que se agregará.
  */
  public void agregarMensaje(Mensaje m){
    int i = 0;
    do{
      if (mensajes[i] == null || mensajes[i].fueEscuchado() == true){
        mensajes[i] = m;
        return;
      }
      i++;
    }
    while (i < numero_mensajes);
    System.out.println("La Contestadora está llena!\n");
    return;
  }

  /**
   * Metodo para escuchar el mensaje mas reciente.
   * Si no hay mensajes sin escuchar, imprime "No hay mensajes sin escuchar.".
  */
  public void escucharMensaje(){
    for (int i = numero_mensajes - 1; i >= 0; i--){
      if (mensajes[i] != null && !mensajes[i].fueEscuchado()){
        String mensaje = mensajes[i].escuchar();
        System.out.println("\nMensaje: " + mensaje + "\n");
        return;
      }
    }
    System.out.println("\nNo hay mensajes sin escuchar.\n");
  }

  /**
   * Metodo para escuchar todos los mensajes sin escuchar.
   * Si no hay mensajes sin escuchar, imprime "No hay mensajes".
  */
  public void escucharMensajes(){
    int count = 0;
    for (int i = 0; i < numero_mensajes; i++){
      if (mensajes[i] != null && !mensajes[i].fueEscuchado()){
        String mensaje = mensajes[i].escuchar();
        System.out.print("\nMensaje " + (count + 1) + ": " + mensaje);
        count++;
      }
    }
    if (count == 0){
      System.out.println("\nNo hay mensajes\n");
    }
    else{
      System.out.println("\n" + count + " mensaje(s) escuchados\n");
    }
  }

  /**
   * Metodo que muestra las opciones de la contestadora y lee la opcion elegida.
   * @return entero con la opcion seleccionada.
  */
  public int opciones(){
    System.out.println("Contestadora");
    System.out.println("1. Agregar mensaje");
    System.out.println("2. Revisar mensaje reciente");
    System.out.println("3. Revisar mensajes");
    System.out.println("4. Salir");
    System.out.print("Seleccione la opcion --> ");
    Scanner in = new Scanner(System.in);
    int opcion = in.nextInt();
    return opcion;
  }

  /**
   * Metodo principal. Crea una contestadora y muestra las opciones.
   * hasta que el usuario elige la opcion 4 (Salir).
   * @param args No se utilizan
  */
  public static void main(String[] args){
    Contestadora contestadora = new Contestadora();
    do{
      int opcion = contestadora.opciones();
      switch (opcion){
        case 1:
          Mensaje mensaje = new Mensaje();
          contestadora.agregarMensaje(mensaje);
          break;
        case 2:
          contestadora.escucharMensaje();
          break;
        case 3:
          contestadora.escucharMensajes();
          break;
        case 4:
          return;
        default:
          System.out.println("Opcion invalida, intente de nuevo");
          break;
      }
    }while (true);
  }
}
