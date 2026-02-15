import java.io.BufferedWriter;
import java.io.IOException;

public class TextElement implements DocumentElement{
    private String text;

    public TextElement(String text){
        this.text = text;
    }
    @Override
    public void render() {
        System.out.println("Textb "+text);
    }

    @Override
    public void writeToFile(BufferedWriter writer) throws IOException {
        writer.write("Text: "+ text);
        writer.newLine();
    }
}
