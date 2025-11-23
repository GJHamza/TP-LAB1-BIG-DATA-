package edu.supmti.hadoop;

import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.BlockLocation;
import org.apache.hadoop.fs.FileStatus;
import org.apache.hadoop.fs.FileSystem;
import org.apache.hadoop.fs.Path;

public class HadoopFileStatus {

    public static void main(String[] args) {

        if (args.length < 3) {
            System.out.println("Usage: <chemin> <nom_fichier> <nouveau_nom>");
            System.exit(1);
        }

        String directory = args[0];
        String fileName = args[1];
        String newName = args[2];

        Configuration conf = new Configuration();

        try (FileSystem fs = FileSystem.get(conf)) {

            Path filePath = new Path(directory + "/" + fileName);

            if (!fs.exists(filePath)) {
                System.out.println("File does not exist");
                System.exit(1);
            }

            FileStatus status = fs.getFileStatus(filePath);

            System.out.println("File Name: " + status.getPath().getName());
            System.out.println("File Size: " + status.getLen());
            System.out.println("File Owner: " + status.getOwner());
            System.out.println("File Permission: " + status.getPermission());
            System.out.println("File Replication: " + status.getReplication());
            System.out.println("Block Size: " + status.getBlockSize());

            BlockLocation[] locations = fs.getFileBlockLocations(status, 0, status.getLen());

            for (BlockLocation block : locations) {
                System.out.println("\nBlock offset: " + block.getOffset());
                System.out.println("Block length: " + block.getLength());
                System.out.print("Block hosts: ");
                for (String host : block.getHosts()) {
                    System.out.print(host + " ");
                }
                System.out.println();
            }

            boolean renamed = fs.rename(filePath, new Path(directory + "/" + newName));
            System.out.println("Rename " + (renamed ? "successful" : "failed"));

        } catch (IOException e) {
            e.printStackTrace();
            System.exit(1);
        }
    }
}
