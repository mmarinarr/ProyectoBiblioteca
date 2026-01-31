package Biblioteca;

public class Estudiante implements Runnable{

    //Id del estudiante (1, 2, 3 ,4 o 5)
    private int id;

    //Número de copias que ha realizado cada alumno, o veces que ha usado una máquina
    private int copiasRealizadas;

    private CentroCopias centro;

    public Estudiante(int id, CentroCopias centro){
        this.id = id;
        this.centro = centro;
    }

    public int getId() {
        return id;
    }

    public int getCopiasRealizadas() {
        return copiasRealizadas;
    }

    @Override
    public void run () {

        //Cálculo del tiempo total de la ejecución : 20 segundos
        long tiempoFin = System.currentTimeMillis() + 20000;

        //Mientras no hayan pasado los 20 segundos
        while (System.currentTimeMillis() < tiempoFin) {

            //Imprimir que el estudiante está estudiando
            System.out.println("Estudiante " + id + " está estudiando");

            //Simulación de un tiempo aleatorio en el cual el estudiante esta estudiando
            try {
                Thread.sleep((int) (Math.random() * 1000));
            } catch (InterruptedException e) {
                //Imprimir error si el hilo (estudiante) es interrumpido
                e.printStackTrace();
            }

            //Cuando acaba, el estudiante solicita una máquina
            System.out.println("Estudiante " + id + " solicita máquina");

            int numMaquina = 0;
            try {
                //Solicitar máquina, si no hay libre, el estudiante espera
                numMaquina = centro.solicitarMaquina(id);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            //Simulación de un tiempo aleatorio en el cual el estudiante esta haciendo copias
            try {
                Thread.sleep((int) (Math.random() * 1000));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            //Incrementar una copia al contador de copias realizadas del estudiante
            copiasRealizadas++;
            //Se libera la máquina
            centro.liberarMaquina(numMaquina, id);

        }
    }
}
