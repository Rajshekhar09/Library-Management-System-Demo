package util;

import java.io.*;
import java.util.ArrayList;

public class FileUtil {

  public static void saveData(String fileName, Object obj) {

    try {
      ObjectOutputStream out = new ObjectOutputStream(
          new FileOutputStream(fileName));

      out.writeObject(obj);

      out.close();

    } catch (Exception e) {
      System.out.println("File Save Error");
    }
  }

  public static Object loadData(String fileName) {

    Object obj = null;

    try {

      ObjectInputStream in = new ObjectInputStream(
          new FileInputStream(fileName));

      obj = in.readObject();

      in.close();

    } catch (Exception e) {

      return new ArrayList<>();
    }

    return obj;
  }
}