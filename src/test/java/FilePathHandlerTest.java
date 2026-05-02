import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FilePathHandlerTest {
    @Test
    void testGetFullFilePath() {
        FilePathHandler handler = new FilePathHandler();
        String result = handler.getFullFilePath("data", "config.txt");

        // Tạo giá trị kỳ vọng dựa trên hệ điều hành hiện tại
        String expected = "data" + java.io.File.separator + "config.txt";
        assertEquals(expected, result);
    }
}