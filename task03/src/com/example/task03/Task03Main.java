package com.example.task03;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Task03Main {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        //здесь вы можете вручную протестировать ваше решение, вызывая реализуемый метод и смотря результат
        // например вот так:


        System.out.println(deserialize(Files.newInputStream(Paths.get("task03/src/main/resources/example1.bin"))));


    }

    public static SampleData deserialize(InputStream inputStream) throws IOException, ClassNotFoundException {
        SampleData deserializedData;
        try (ObjectInputStream ois = new ObjectInputStream(inputStream)) {
            deserializedData = (SampleData) ois.readObject();
        }
        return deserializedData;
    }
}
