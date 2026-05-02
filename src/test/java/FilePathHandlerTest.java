import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FilePathHandlerTest {
    @Test
    void testGetFullFilePath() {
        FilePathHandler handler = new FilePathHandler();
        // Test này mong đợi format Windows, sẽ bị lỗi trên Ubuntu/macOS
        String result = handler.getFullFilePath("data", "config.txt");
        assertEquals("data\\config.txt", result);
    }
}