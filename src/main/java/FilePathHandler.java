import java.nio.file.Path;
import java.nio.file.Paths;

public class FilePathHandler {
    public String getFullFilePath(String folder, String fileName) {
        Path path = Paths.get(folder, fileName);
        return path.toString();
    }
}