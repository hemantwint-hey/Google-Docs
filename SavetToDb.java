public class SavetToDb implements Persistence {
    @Override
    public void Save(Document doc) {
        System.out.println("Saving document to database...");
        doc.render();
    }
}
