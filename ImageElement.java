import java.io.BufferedWriter;
import java.io.IOException;

public class ImageElement implements DocumentElement{
    private String imagePath;
    public ImageElement(String imagePath){
        this.imagePath = imagePath;
    }
    @Override
    public void render() {
        System.out.println("Image "+ imagePath);
    }

    @Override
    public void writeToFile(BufferedWriter writer) throws IOException {
        writer.write("IMAGE " + imagePath);
        writer.newLine();
    }
}
