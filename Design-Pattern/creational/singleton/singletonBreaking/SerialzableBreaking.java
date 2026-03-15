package singletonBreaking;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class SerialzableBreaking {
    public static void main(String[] args) {
        SerializableCacheManager instance1 = SerializableCacheManager.getInstance();

        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream("cache.ser"));
            objectOutputStream.writeObject(instance1);
            objectOutputStream.close();

            ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream("cache.ser"));
            SerializableCacheManager instance2 = (SerializableCacheManager) objectInputStream.readObject();

            System.out.println(instance1.hashCode());
            System.out.println(instance2.hashCode());

            objectInputStream.close();
        } catch (IOException | ReflectiveOperationException e) {
            e.printStackTrace();
        }
    }
}
