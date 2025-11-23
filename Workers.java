class Student implements Runnable {
    private LibraryBook book;

    public Student(LibraryBook book) {
        this.book = book;
    }

    @Override
    public void run() {
        try {
            while (true) {
                book.borrowToRead();
                Thread.sleep((long) (Math.random() * 2000) + 1000);
                book.returnBook();
                Thread.sleep(2000);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

class Librarian implements Runnable {
    private LibraryBook book;

    public Librarian(LibraryBook book) {
        this.book = book;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Thread.sleep(5000); 
                book.startRepair();
                Thread.sleep(1500);
                book.finishRepair();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

