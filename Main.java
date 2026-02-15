public class Main {

    public static void main(String[] args) {

        Persistence persistence = new SaveToFile("document.txt");
        // You can switch strategy easily:
        // Persistence persistence = new SaveToDb();

        DocumentEditor editor = new DocumentEditor(persistence);

        editor.addText("Hello Hemant");
        editor.addImage("profile.png");
        editor.addText("This is a production-level LLD example.");

        editor.render();
        editor.save();
    }
}
