package barraprogreso; // // Etiqueta para decir: "Esto va en la caja barraprogreso".

import javax.swing.*; // // Trae muchas herramientas para hacer ventanas y botones.
import org.netbeans.lib.awtextra.AbsoluteConstraints; // // Trae una herramienta para decirle exactamente DÓNDE poner las cosas.
import org.netbeans.lib.awtextra.AbsoluteLayout; // // Trae una herramienta para que la ventana use el sistema de posición exacta.

public class vInicio extends JFrame{ // // Creamos la ventana de Inicio.
     JLabel etiUsuario,etiPassword; // // Creamos espacios para las etiquetas de "Usuario" y "Password".
     JTextField txtUsuario; // // Creamos un espacio para la caja de texto donde se escribe el Usuario.
     JPasswordField txtPassword; // // Creamos un espacio para la caja de texto donde se escribe la Contraseña (se esconde al escribir).
     JButton btnAceptar, btnCancelar; // // Creamos espacios para los botones "Aceptar" y "Cancelar".

     public vInicio(){ // // Empieza la parte que CONSTRUYE la ventana de Inicio.
          this.setTitle("Inicio"); // // Le pone el nombre "Inicio" a la barrita de arriba de la ventana.
          this.setDefaultCloseOperation(EXIT_ON_CLOSE); // // Dice que al presionar la "X", el programa debe cerrarse.
          this.setSize(250, 200); // // Define el tamaño de la ventana (250 de ancho, 200 de alto).
          this.setLocationRelativeTo(null); // // Hace que la ventana aparezca justo en el centro de la pantalla.
          this.setResizable(false); // // No permite que podamos cambiar el tamaño de la ventana.
          this.getContentPane().setLayout(new AbsoluteLayout()); // // Le dice a la ventana que vamos a poner las cosas en un lugar EXACTO.
          etiUsuario=new JLabel("Usuario:"); // // Crea la etiqueta de texto que dice "Usuario:".
          etiPassword=new JLabel("Password:"); // // Crea la etiqueta de texto que dice "Password:".
          txtUsuario=new JTextField(); // // Crea la caja de texto vacía para escribir el Usuario.
          txtPassword=new JPasswordField(); // // Crea la caja de texto vacía para escribir la Contraseña.
          btnAceptar=new JButton("Aceptar"); // // Crea el botón "Aceptar".
          btnCancelar=new JButton("Cancelar"); // // Crea el botón "Cancelar".
          this.getContentPane().add(etiUsuario,new AbsoluteConstraints(10,20,100,20)); // // Coloca la etiqueta "Usuario:" en la posición (10, 20).
          this.getContentPane().add(etiPassword,new AbsoluteConstraints(10,50,100,20)); // // Coloca la etiqueta "Password:" en la posición (10, 50).
          this.getContentPane().add(txtUsuario,new AbsoluteConstraints(110,20,100,20)); // // Coloca la caja de texto del Usuario en la posición (110, 20).
          this.getContentPane().add(txtPassword,new AbsoluteConstraints(110,50,100,20)); // // Coloca la caja de texto de la Contraseña en la posición (110, 50).
          this.getContentPane().add(btnAceptar,new AbsoluteConstraints(10,90,90,20)); // // Coloca el botón "Aceptar" en la posición (10, 90).
          this.getContentPane().add(btnCancelar,new AbsoluteConstraints(110,90,90,20)); // // Coloca el botón "Cancelar" en la posición (110, 90).
          this.setVisible(true); // // Hace que la ventana de Inicio sea visible cuando el programa arranca.
     } // // Aquí termina de construir la ventana.


}