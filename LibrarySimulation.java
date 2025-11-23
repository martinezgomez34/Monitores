public class LibrarySimulation {
    public static void main(String[] args) {
        System.out.println("--- Library System Started ---");
        LibraryBook rareBook = new LibraryBook();

        Thread librarian = new Thread(new Librarian(rareBook), "La divina Comedia");

        Thread s1 = new Thread(new Student(rareBook), "Luis");
        Thread s2 = new Thread(new Student(rareBook), "Eduardo");
        Thread s3 = new Thread(new Student(rareBook), "Carlos");

        s1.start();
        s2.start();
        s3.start();
        librarian.start();
    }
}
