package main;

public class Prinicpal {
	public static Alumno[] alumnos = new Alumno[5];  
    public static int indice = 0;                    
    public static void main(String[] args) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Main();
            }
        });
    }

}
