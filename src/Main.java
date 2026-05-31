public class Main {
    public static void main(String[] args) {
        Author stephenKing = new Author("Стивен", "Кинг");
        Author vladimirNabokov = new Author("Владимир", "Набоков");

        Book greenMile = new Book("Зелёная миля", stephenKing, 1996);
        Book lolita = new Book("Лолита", vladimirNabokov, 0);

        lolita.setPublicationYear(1955);

        System.out.println();
        System.out.println("Книга: " + greenMile.getName());
        System.out.println("Автор: " + greenMile.getAuthor().getFirstName() + " " + greenMile.getAuthor().getLastName());
        System.out.println("Год публикации: " + greenMile.getPublicationYear());
        System.out.println();
        System.out.println("Книга: " + lolita.getName());
        System.out.println("Автор: " + lolita.getAuthor().getFirstName() + " " + lolita.getAuthor().getLastName());
        System.out.println("Год публикации: " + lolita.getPublicationYear());
    }
}