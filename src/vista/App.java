package vista;

import java.util.Scanner;

import javax.swing.JOptionPane;

import modelo.MiClase;

public class App 
{
  public static void main(String[] args) {
    Scanner consola = new Scanner(System.in);
    
    // System.out.print("ingresar valor de a: ");
    var a = Integer.parseInt(JOptionPane.showInputDialog("ingresar el valor de A: "));
    
    // System.out.print("ingresar valor de b: ");
    var b = Integer.parseInt(JOptionPane.showInputDialog("ingresar el valor de B: "));
    
    MiClase miObjeto = new MiClase(a, b);
    var c = miObjeto.sumar();
    JOptionPane.showMessageDialog(null, "el resultado es: " + c);
    
  } 
}
