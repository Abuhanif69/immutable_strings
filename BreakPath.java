public class BreakPath {
    public static void main(String[] args) {
        String fullPath = "C:/Users/Hanif/Documents/Program.java";
        fullPath = fullPath.toUpperCase();
        char driveLetter = fullPath.charAt(0);
        int lastSlashIndex = fullPath.lastIndexOf('/');
        String path = fullPath.substring(0, lastSlashIndex);
        int dotIndex = fullPath.lastIndexOf('.');
        String fileName = fullPath.substring(lastSlashIndex + 1);
        String extension = fullPath.substring(dotIndex);
        System.out.println("Drive Letter: " + driveLetter);
        System.out.println("Path: " + path);
        System.out.println("File Name: " + fileName);
        System.out.println("Extension: " + extension);
    }
}
