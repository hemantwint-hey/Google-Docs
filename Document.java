import java.io.BufferedWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Document {
   private List<DocumentElement> elements = new ArrayList<>();
   public void addElement(DocumentElement documentElement){
       elements.add(documentElement);
   }
   public void render(){
      for(DocumentElement element : elements){
            element.render();
      }
   }

   public void writeToFile(BufferedWriter writer) throws IOException {
      for(DocumentElement element : elements){
         element.writeToFile(writer);
      }
   }
}
