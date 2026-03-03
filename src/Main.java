import javax.swing.*;
import java.util.*;
void main() {

    // para que el usuario pueda escribir
    Scanner teclado = new Scanner(System.in);

    //LISTA
    ArrayList<PERSONAJE> LISTA_PERSONAJE = new ArrayList<>();

    int opcion ;
    String nombre1 = " ";

    do {

        switch (opcion) {
            System.out.println("""
                ELIGE UNA OPCION:
                
                1.CREAR PERSONAJES
                2.BUSCAR
                3.GENERAR EXPERIENCIA
                4.SUBIR NIVEL
                5.APLICAR DAÑO
                6.CURARLO
                7.MOSTRAR ESTADO INICIAL
                8.SALIR
                
                """);
            case 1:
                System.out.println("DIGITA EL NOMBRE DE TU PERSONAJE: ");
                nombre1=  teclado.int();

        }


    }
    while (opcion != 8);


}