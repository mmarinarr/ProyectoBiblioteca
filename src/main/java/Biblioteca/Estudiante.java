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

        //Cálculo del tiempo total de la ejecución 20 segundos
        long tiempoFin = System.currentTimeMillis() + 20000;

        //Mientras no hayan pasado los 20 segundos
        while (System.currentTimeMillis() < tiempoFin) {

            try {
                //Imprimir que el estudiante está estudiando
                System.out.println("Estudiante " + id + " está estudiando");
                //Simulación de un tiempo aleatorio en el cual el estudiante está estudiando
                Thread.sleep((int) (Math.random() * 1000));

                //Cuando acaba, el estudiante solicita una máquina
                System.out.println("Estudiante " + id + " solicita máquina");
                int numMaquina = centro.solicitarMaquina(id);

                System.out.println("Estudiante " + id  + " termina y libera máquina " + (numMaquina + 1));
                //Simulación de un tiempo aleatorio en el cual el estudiante está haciendo copias
                Thread.sleep((int) (Math.random() * 1000));

                //Incrementar una copia al contador de copias realizadas del estudiante
                copiasRealizadas++;
                //Se libera la máquina
                centro.liberarMaquina(numMaquina, id);

            } catch (InterruptedException e) {
                //Imprimir error si el hilo (estudiante) es interrumpido
                e.printStackTrace();
            }

        }
    }
}
