/*
Изучить приложенный файл.
Создать набор классов, исчерпывающе описывающих предметную область.
Предметной областью на данном этапе является траектория.
Как минимум, у траектории должны быть данные как по самой траектории, так и по файлу,
из которого она считана (путь, формат, содержимое, м.б. ещё что-то).
/time (t0 = 2)
/x
/y
/z
/пройденный путь
/перемещение от старта
*/
package org.example;

import org.example.Time;

import java.io.*;
import java.util.Scanner;
import org.example.FilePath;
import org.apache.commons.io.FilenameUtils;
import java.util.Arrays;


public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter the Path : ");
        String path = br.readLine();
        File file = new File(path);
        Scanner sc = new Scanner(file);
        System.out.println("Full file:\n");

//        // entire file output
//        while (sc.hasNextLine()) {
//            System.out.println(sc.nextLine());
//        }

        while (sc.hasNextLine()) {
            String[] parts = sc.nextLine().trim().split("\\s+");
//            for (int i = 0; i < parts.length; i++) {
////              String part = parts[i];
//                System.out.printf(parts[0] + " ");
////              todo: parts types (double)
//            }
            // time output
            System.out.printf(parts[0] + " ");
        }

        // file absolute path
        System.out.println(path);

        // file extension output
        System.out.println(FilenameUtils.getExtension(path));
    }
}




//        FilePath path = new FilePath();
//        FileExtension extension = new FileExtension();

//        System.out.println("Enter the path ");
//        File file = new File(path.getPath());
//
//        Scanner sc = new Scanner(file);
//
//        System.out.println(sc.nextLine());

//        System.out.println(extension.getExtension());

//        sc.close();
        // Time result = new Time();
        // System.out.println(result.getTime());
//    }
//}


//{
//    public static void main(String[] args) throws Exception
//    {
//        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
//
//        System.out.print("Enter the Path : ");
//
//        // Reading File name
//        String path = br.readLine();
//
//        // pass the path to the file as a parameter
//        File file = new File(path);
//
//        Scanner sc = new Scanner(file);
//
//        while (sc.hasNextLine())
//            System.out.println(sc.nextLine());
//    }
//}

