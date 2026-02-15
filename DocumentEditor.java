public class DocumentEditor {
    private Document document;
    private Persistence persistance;

    public DocumentEditor(Persistence persistance){
        this.document = new Document();
        this.persistance = persistance;
    }
    public void addText(String text){
        document.addElement(new TextElement(text));
    }
    public void addImage(String imagePath){
        document.addElement(new ImageElement(imagePath));
    }
    public void render(){
        document.render();
    }
    public void save(){
        persistance.Save(document);
    }
}
