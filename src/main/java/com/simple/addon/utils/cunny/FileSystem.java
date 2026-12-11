package com.simple.addon.utils.cunny;

import com.simple.addon.Simple;

import java.io.*;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;

public class FileSystem {
    public static final Path CUNNY_PATH = Paths.get(System.getProperty("user.dir")).resolve("Simple");
    public static final Path COMPATIBILITY_PATH = CUNNY_PATH.resolve("compatibility");
    public static final Path GELBOORU_PATH = CUNNY_PATH.resolve("gelbooru");

    public static void writeImage(String url, String path) {
        writeImage(url, Paths.get(path));
    }

    public static void writeImage(String url, Path path) {
        FileSystem.mkdir(path);
        try {
            InputStream inputStream = new URL(url).openStream();
            OutputStream outputStream = Files.newOutputStream(path);

            byte[] b = new byte[2048];
            int length;

            while ((length = inputStream.read(b)) != -1) {
                outputStream.write(b, 0, length);
            }

            inputStream.close();
            outputStream.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static String getExtension(String pathStr) {
        Path path = Paths.get(pathStr);

        if (Files.isDirectory(path)) return "FOLDER";
        else if (Files.isRegularFile(path)) {
            var newPath = path.getFileName().toString();
            var splitPath = newPath.split("\\.");
            return splitPath.length == 0 ? "txt" : splitPath[splitPath.length - 1];
        } else {
            var splitPath = pathStr.split("\\.");
            return splitPath.length == 0 ? "txt" : splitPath[splitPath.length - 1];
        }
    }

    public static void writeUrl(String url, Path path) {
        try (InputStream inputStream = new URL(url).openStream()) {
            write(path, new String(inputStream.readAllBytes()), "utf-8");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void write(String path, String value) {
        write(Paths.get(path), value);
    }

    public static void write(Path path, String value) {
        write(path, value, "UTF-8");
    }

    public static void write(Path path, String value, String charset) {
        mkdir(path.toAbsolutePath());
        try {
            OutputStream fos = Files.newOutputStream(path);
            DataOutputStream outStream = new DataOutputStream(new BufferedOutputStream(fos));
            outStream.write(value.getBytes(charset));
            outStream.close();

            InputStream fis = Files.newInputStream(path);
            DataInputStream reader = new DataInputStream(fis);
            if (!Arrays.equals(reader.readAllBytes(), value.getBytes(charset))) {
                Simple.LOG.warn("The content written to: " + path.toAbsolutePath() + " was invalid, please check it.");
            }
            reader.close();
        } catch (IOException e) {
            if (Files.exists(path)) {
                path.toFile().deleteOnExit(); //nio moment
                Simple.LOG.warn("Write attempt of: " + path.toAbsolutePath() + " was invalid, will be deleted.");
            } else {
                Simple.LOG.warn("Write attempt of: " + path.toAbsolutePath() + " was invalid, wasn't written.");
            }
        }
    }

    public static String read(String path) {
        return read(Paths.get(path));
    }

    public static String read(Path path) {
        if (Files.isDirectory(path)) {
            Simple.LOG.warn("The file at: " + path.toAbsolutePath() + " was attempted to be read and is a directory.");
            return "";
        }
        try {
            return Files.readString(path);
        } catch (IOException e) {
            return "";
        }
    }

    public static byte[] readRaw(Path path) {
        if (Files.isDirectory(path)) {
            Simple.LOG.warn("The file at: " + path.toAbsolutePath() + " was attempted to be read and is a directory.");
            return new byte[0];
        }
        try {
            return Files.readAllBytes(path);
        } catch (IOException e) {
            return new byte[0];
        }
    }

    public static void mkdir(Path path) {
        if (path.getFileName().toString().contains(".")) {
            path = path.getParent();
        }

        try {
            Files.createDirectories(path);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
