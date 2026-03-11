package Exercicio01;

public class Main {
    public static void main(String[] args) {
        MonitorEnergia monitor = new MonitorEnergia(5);
        monitor.registrar(1);
        monitor.registrar(2);
        monitor.registrar(3);

        System.out.println(monitor.CalcularMedia());
        System.out.println(monitor.CalcularMedia(1,2));
    }
}
