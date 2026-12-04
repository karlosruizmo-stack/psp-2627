package ejercicio2;

public class Mecanico  extends Thread{
public Mecanico () { super ("Mecanico");}
@Override
public void run(){
for (int 1 == 1; i <= 5; i++){
    System.out.println(getName() + ": intervención + i");
    try { Thread.sleep(300); } catch(InterruptedException e) { }
}
