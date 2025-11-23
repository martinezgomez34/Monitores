public class LibraryBook {
    private int activeReaders;      
    private boolean isRepairing;    

    public LibraryBook() {
        this.activeReaders = 0;
        this.isRepairing = false;
    }

    // Un estudiante solicita leer
    public synchronized void borrowToRead() throws InterruptedException {
        while (isRepairing) {
            wait();
        }
        activeReaders++;
        System.out.println("Estudiante " + Thread.currentThread().getName() + " esta leyendo. Lectores totales: " + activeReaders);
    }

    // Un estudiante devuelve el libro
    public synchronized void returnBook() {
        activeReaders--;
        System.out.println("Estudiante " + Thread.currentThread().getName() + " termino de leer. Lectores totales: " + activeReaders);
        if (activeReaders == 0) {
            notifyAll();
        }
    }

    // El bibliotecario solicita editar (Escritura)
    public synchronized void startRepair() throws InterruptedException {
        while (activeReaders > 0 || isRepairing) {
            wait();
        }
        isRepairing = true;
        System.out.println("EL BIBLIOTECARIO tomo el libro para Editar.");
    }

    // El bibliotecario termina
    public synchronized void finishRepair() {
        isRepairing = false;
        System.out.println("EL BIBLIOTECARIO termino la de editar. El libro esta disponible.");
        notifyAll();
    }
}