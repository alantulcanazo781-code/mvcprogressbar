package barraprogreso; // // Es como poner una etiqueta para decir: "Este código pertenece a la caja llamada barraprogreso".

import java.awt.event.ActionEvent; // // Trae herramientas para saber si algo pasó, como si alguien presionó un botón.
import java.awt.event.ActionListener; // // Trae la herramienta para que el programa pueda escuchar si se presiona un botón.
import java.util.logging.Level; // // (Esta línea trae herramientas que no se usan en este código, se pueden ignorar.)
import java.util.logging.Logger; // // (Esta línea trae herramientas que no se usan en este código, se pueden ignorar.)
import javax.swing.JOptionPane; // // Trae la herramienta para mostrar mensajes de alerta o información en una pequeña ventana.

public class Controller implements ActionListener { // // Creamos el "cerebro" del programa llamado Controller, y le decimos que va a escuchar los clics.

    vInicio vi; // // Creamos un espacio para guardar la ventana de Inicio (donde pones el usuario).
    vProgress vp; // // Creamos un espacio para guardar la ventana de Progreso (la barra que se llena).
    vHola vh; // // Creamos un espacio para guardar la ventana de Hola (el mensaje final).
    String user = "", pass = ""; // // Creamos dos casillas de texto vacías llamadas 'user' y 'pass' para guardar lo que escribas.

    public Controller() { // // Empieza la parte que se ejecuta cuando el programa arranca.
        vi = new vInicio(); // // Construye la ventana de Inicio y la guarda.
        vi.btnAceptar.addActionListener(this); // // Dice: "Cuando alguien haga clic en el botón Aceptar, avísame a mí (el Controller)".
        vi.btnCancelar.addActionListener(this); // // Dice: "Cuando alguien haga clic en el botón Cancelar, avísame a mí".
        vh = new vHola(); // // Construye la ventana de Hola y la guarda.
        vh.btnFinalizar.addActionListener(this); // // Dice: "Cuando alguien haga clic en el botón Finalizar, avísame a mí".

    } // // Aquí termina la parte que se ejecuta al arrancar.

    @Override // // Esta nota indica que vamos a usar la herramienta de "escuchar botones".
    public void actionPerformed(ActionEvent e) { // // Esta parte se ejecuta SOLO cuando alguien hace clic en un botón.
        if (e.getSource() == vi.btnAceptar) { // // Pregunta: "¿El botón que acaban de presionar fue el de Aceptar?"
            try { // // Intenta hacer esto (podría fallar si los campos están vacíos).
                user = vi.txtUsuario.getText(); // // Guarda lo que escribiste en el campo de Usuario.
                pass = vi.txtPassword.getText(); // // Guarda lo que escribiste en el campo de Contraseña.
            } catch (Exception ex) { // // Si falló algo (por ejemplo, si los campos estaban vacíos)...
                JOptionPane.showMessageDialog(this.vi, "Campos Vacios"); // // ...muestra un mensaje de alerta que dice: "Campos Vacios".
            } // // Aquí termina la parte de intentar leer el usuario y la contraseña.
            if (user.equals("admin") && pass.equals("123")) { // // Pregunta: "¿El usuario es 'admin' Y la contraseña es '123'?"
                vp = new vProgress(); // // Si es correcto, construye la ventana de Progreso.
                vp.setVisible(true); // // Muestra la ventana de Progreso.
                vi.setVisible(false); // // Esconde la ventana de Inicio.
                Thread t = new Thread(new Runnable() { // // Prepara una tarea para que se haga al mismo tiempo que el resto del programa (la barra que se mueve).
                    @Override // // Indica que vamos a definir la tarea.
                    public void run() { // // Esta es la tarea que se va a hacer: mover la barra.
                        int c = 0; // // Creamos un contador llamado 'c' y le ponemos el número cero.
                        while (c <= 100) { // // Repite esto mientras el contador 'c' sea menor o igual a 100.
                            try { // // Intenta hacer esto (podría fallar la pausa).
                                vp.progress.setValue(c); // // Le dice a la barra de progreso que se llene hasta el número que tiene el contador 'c'.
                                Thread.sleep(100); // // Hace una pequeña pausa de 100 milisegundos (un parpadeo).
                                c++; // // Aumenta el contador 'c' en uno.
                            } catch (InterruptedException ex) { // // Si la pausa se interrumpe, no hace nada.

                            } // // Aquí termina la parte de intentar rellenar la barra.
                            if(c>100){ // // Pregunta: "¿El contador ya pasó de 100?"
                                vh.setVisible(true); // // Si pasó de 100, muestra la ventana de Hola.
                                vp.setVisible(false); // // Esconde la ventana de Progreso.
                            } // // Termina el chequeo del contador.
                        } // // Termina de repetir (el while).
                    } // // Termina la tarea de mover la barra.
                }); // // Aquí termina la preparación de la tarea.
                t.start(); // // Comienza a hacer la tarea de mover la barra.
            } else { // // Si el usuario Y/O la contraseña NO son correctos...
                JOptionPane.showMessageDialog(this.vi, "Usuario y/o contraseña incorrecta"); // // ...muestra un mensaje de alerta que dice que están mal.
            } // // Termina el chequeo de usuario y contraseña.

        } // // Termina el chequeo del botón "Aceptar".
        if (e.getSource() == vi.btnCancelar|| e.getSource()==vh.btnFinalizar) { // // Pregunta: "¿Se presionó el botón Cancelar O el botón Finalizar?"
            System.exit(0); // // Si es cualquiera de esos, cierra el programa por completo.
        } // // Termina el chequeo de los botones de cerrar.

    } // // Aquí termina la parte que se ejecuta cuando se hace clic en cualquier botón.

    public static void main(String[] args) { // // Esta es la puerta de inicio del programa.
        Controller c = new Controller(); // // Crea un nuevo "cerebro" (el Controller) y con eso, el programa comienza a funcionar.
    } // // Termina la puerta de inicio.

}