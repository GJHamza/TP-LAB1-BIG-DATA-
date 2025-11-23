package edu.supmti.hadoop;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.FSDataOutputStream;
import org.apache.hadoop.fs.FileSystem;
import org.apache.hadoop.fs.Path;

public class WriteHDFS {

    public static void main(String[] args) {

        if (args.length < 2) {
            System.out.println("Usage: <chemin_fichier> <texte>");
            System.exit(1);
        }

        Configuration conf = new Configuration();

        try (FileSystem fs = FileSystem.get(conf)) {

            Path file = new Path(args[0]);

            if (!fs.exists(file)) {
                try (FSDataOutputStream out = fs.create(file)) {
                    out.write((args[1] + System.lineSeparator()).getBytes(StandardCharsets.UTF_8));
                }
            } else {
                System.out.println("File already exists!");
            }

        } catch (IOException e) {
            e.printStackTrace();
            System.exit(1);
        }
    }
}
