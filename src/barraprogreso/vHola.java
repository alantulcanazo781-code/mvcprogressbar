package barraprogreso; // // Etiqueta para decir: "Esto va en la caja barraprogreso".

import java.awt.Color; // // Trae la herramienta para usar colores.
import java.awt.Font; // // Trae la herramienta para cambiar el tipo de letra.
import javax.swing.*; // // Trae muchas herramientas para hacer ventanas y botones.
import static javax.swing.JFrame.EXIT_ON_CLOSE; // // Una herramienta para que la ventana se cierre por completo si presionas la "X".
import org.netbeans.lib.awtextra.AbsoluteConstraints; // // Trae una herramienta para decirle exactamente DÓNDE poner las cosas.
import org.netbeans.lib.awtextra.AbsoluteLayout; // // Trae una herramienta para que la ventana use el sistema de posición exacta.

public class vHola extends JFrame { // // Creamos la ventana llamada vHola.

    JLabel etiHola; // // Creamos un espacio para guardar una etiqueta de texto (el "Hola Mundo").
    JButton btnFinalizar; // // Creamos un espacio para guardar el botón de "Finalizar".

    public vHola() { // // Empieza la parte que CONSTRUYE la ventana de Hola.
        this.setTitle("Hola Mundo"); // // Le pone el nombre "Hola Mundo" a la barrita de arriba de la ventana.
        this.setDefaultCloseOperation(EXIT_ON_CLOSE); // // Dice que al presionar la "X", el programa debe cerrarse.
        this.setSize(500, 200); // // Define el tamaño de la ventana (500 de ancho, 200 de alto).
        this.setLocationRelativeTo(null); // // Hace que la ventana aparezca justo en el centro de la pantalla.
        this.setResizable(false); // // No permite que podamos cambiar el tamaño de la ventana con el ratón.
        this.getContentPane().setLayout(new AbsoluteLayout()); // // Le dice a la ventana que vamos a poner las cosas en un lugar EXACTO (coordenadas).
        etiHola = new JLabel("Hola Mundo"); // // Crea la etiqueta de texto y le pone "Hola Mundo".
        etiHola.setFont(new Font("Arial Black", 1, 40)); // // Le pone un tipo de letra grande y llamativo (Arial Black, en negrita, tamaño 40).
        btnFinalizar = new JButton("Finalizar"); // // Crea el botón y le pone el texto "Finalizar".
        this.getContentPane().add(etiHola, new AbsoluteConstraints(100, 50, 476, 40)); // // Pone la etiqueta "Hola Mundo" en las coordenadas (100, 50).
        this.getContentPane().add(btnFinalizar, new AbsoluteConstraints(200, 100, 100, 40)); // // Pone el botón "Finalizar" en las coordenadas (200, 100).
    } // // Aquí termina de construir la ventana.

}