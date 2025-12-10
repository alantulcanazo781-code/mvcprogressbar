package barraprogreso; // // Etiqueta para decir: "Esto va en la caja barraprogreso".

import java.awt.Color; // // Trae la herramienta para usar colores.
import javax.swing.*; // // Trae muchas herramientas para hacer ventanas y botones.
import static javax.swing.JFrame.EXIT_ON_CLOSE; // // Una herramienta para que la ventana se cierre por completo si presionas la "X".
import org.netbeans.lib.awtextra.AbsoluteConstraints; // // Trae una herramienta para decirle exactamente DÓNDE poner las cosas.
import org.netbeans.lib.awtextra.AbsoluteLayout; // // Trae una herramienta para que la ventana use el sistema de posición exacta.

public class vProgress extends JFrame { // // Creamos la ventana de Progreso (donde está la barra).

    JProgressBar progress; // // Creamos un espacio para guardar la Barra de Progreso.

    public vProgress() { // // Empieza la parte que CONSTRUYE la ventana de Progreso.
        this.setTitle("ProgressBar"); // // Le pone el nombre "ProgressBar" a la barrita de arriba de la ventana.
        this.setDefaultCloseOperation(EXIT_ON_CLOSE); // // Dice que al presionar la "X", el programa debe cerrarse.
        this.setSize(500, 200); // // Define el tamaño de la ventana (500 de ancho, 200 de alto).
        this.setLocationRelativeTo(null); // // Hace que la ventana aparezca justo en el centro de la pantalla.
        this.setResizable(false); // // No permite que podamos cambiar el tamaño de la ventana.
        this.getContentPane().setLayout(new AbsoluteLayout()); // // Le dice a la ventana que vamos a poner las cosas en un lugar EXACTO.
        progress= new JProgressBar(0, 100); // // Crea la Barra de Progreso y le dice que irá de 0 a 100.
        progress.setStringPainted(true); // // Dice que debe mostrar el porcentaje (%) escrito dentro de la barra.
        progress.setBackground(Color.red); // // Pinta el fondo (la parte vacía) de la barra de color ROJO.
        progress.setForeground(Color.yellow); // // Pinta el color de avance (la parte que se llena) de color AMARILLO.
        progress.setBorderPainted(true); // // Dice que debe mostrar un borde alrededor de la barra.
        this.getContentPane().add(progress, new AbsoluteConstraints(10, 50, 450, 40)); // // Pone la barra de progreso en las coordenadas (10, 50).

    } // // Aquí termina de construir la ventana.


}