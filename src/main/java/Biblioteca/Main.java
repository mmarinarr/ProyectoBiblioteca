package Biblioteca;

public class Main {

    public static void main(String[] args){

        //Número de máquinas del centro
        CentroCopias centro = new CentroCopias(2);

        //Array scon el número de estudiantes y de hilos
        Estudiante[] estudiantes = new Estudiante[5];
        Thread[] hilos = new Thread[5];


        for (int i = 0; i < 5; i++){
            //Cada estudiante recibe un id del 1 al 5, si ponemos i tal cual, se asignan los números del 0 al 4
            estudiantes[i] = new Estudiante(i +1 , centro);

            //Creamos hilos para los estudiantes
            hilos[i] = new Thread(estudiantes[i]);
        }

        //Se arrancan todos los hilos, los estudiantes empiezan a estudiar y a hacer copias
        for (int i = 0; i < 5; i++){
            hilos[i].start();
        }

        //Se espera a que cada hilo complete su ciclo
        for (int i = 0; i < 5; i++){
            try {
                hilos[i].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("---- Copias totales realizadas ----");

        //Imprimimos finalmente la lista de estudiantes con las copias realizadas finalmente
        for (int i = 0; i < 5; i++){
            System.out.println("Estudiante " + (i + 1) + " hizo copias " + estudiantes[i].getCopiasRealizadas() + " veces");

        }

    }

}