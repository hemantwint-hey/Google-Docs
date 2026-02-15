import java.io.BufferedWriter;
import java.io.IOException;
public interface DocumentElement {
    void render();
    void writeToFile(BufferedWriter writer) throws IOException;
}
