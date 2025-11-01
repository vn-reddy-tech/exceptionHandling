import java.io.*;

class Example7 {
    void readFile() throws IOException {
        FileReader fr = new FileReader("Narendra"); 
        fr.read();
        fr.close();
    }

    public static void main(String[] args) {
        try {
            new Example7().readFile();
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}
