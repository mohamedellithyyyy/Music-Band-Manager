package managers;

import exceptions.FileLoadException;
import java.io.*;


/**
 * The type File manager.
 */
public class FileManager {
    private String filePath;

    /**
     * Instantiates a new File manager.
     */
    public FileManager() {
        this.filePath = System.getenv("MUSIC_FILE");
        if (filePath == null) {
            throw new RuntimeException("Environment variable MUSIC_FILE is not set");
        }
    }

    /**
     * Read string.
     *
     * @return the string
     */
    public String read() {
        try {
            FileInputStream stream = new FileInputStream(filePath);
            InputStreamReader reader = new InputStreamReader(stream, "UTF-8");
            BufferedReader br = new BufferedReader(reader);

            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line).append("\n");
            }

            br.close();
            return sb.toString();

        } catch (Exception e) {
            throw new RuntimeException("Cannot read file: " + e.getMessage());
        }
    }

    /**
     * Write.
     *
     * @param content the content
     */
    public void write(String content) {
        try {
            FileWriter fw = new FileWriter(filePath);
            BufferedWriter bw = new BufferedWriter(fw);

            bw.write(content);
            bw.close();

        } catch (Exception e) {
            throw new RuntimeException("Cannot write file: " + e.getMessage());
        }
    }
}
