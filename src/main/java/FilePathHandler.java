public class FilePathHandler {
    public String getFullFilePath(String folder, String fileName) {
        // Cố tình dùng dấu gạch chéo ngược của Windows (\)
        return folder + "\\" + fileName;
    }
}