package Biblioteca;

public class CentroCopias {

    //Declaración para que las máquinas tengan un valor booleano = true(libre) o false(ocupada)
    private boolean[] maquinas;

    //Inicializar el número de máquinas disponibles y hacer que todas esten libres al principio con el valor true
    public CentroCopias(int numMaquinas){
        maquinas = new boolean[numMaquinas];
        for (int i = 0; i < maquinas.length; i++){
            maquinas [i] = true;
        }
    }

    //Creación de un método que nos permita comprobar si hay máquinas libres
    private boolean hayMaquinaLibre() {
        for (boolean libre : maquinas) {
            if (libre) return true;
        }
        return false;
    }

    //Solicitar una máquina, y mediante el método anterior comprobar si está libre
    public synchronized int solicitarMaquina(int idEstudiante) throws InterruptedException {
        //Si no hay máquina libre el estudiante espera
        while (!hayMaquinaLibre()){
            wait();
        }

        //Buscar la primera máquina que esté libre, marcarla como ocupada e imprimir que estudiante la ha ocupado
        for (int i = 0; i < maquinas.length; i++) {

            if (maquinas[i]) {
                maquinas[i] = false;
                System.out.println("Estudiante " + idEstudiante + " usa máquina " + (i + 1));
                return i;
            }
        }
        return idEstudiante;
    }

    //Liberar las máquinas cuando queden libres y notificar al resto de estudiantes
    public synchronized void liberarMaquina(int numMaquina, int idEstudiante) {
        maquinas [numMaquina] = true;
        System.out.println("Estudiante " + idEstudiante  + " termina y libera máquina " + (numMaquina + 1));
        notifyAll();
    }

}
