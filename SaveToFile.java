
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class SaveToFile implements Persistence {
    private String filePath;

    public SaveToFile(String filePath){
         this.filePath = filePath;
    }

    @Override
    public void Save(Document document) {
        try(BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(filePath))){
            document.writeToFile(bufferedWriter);
            System.out.println("Document Saved Successfully to " + filePath);
        }
        catch (IOException e){
            System.out.println("Error saving document: " + e.getMessage());
        }
    }
}
