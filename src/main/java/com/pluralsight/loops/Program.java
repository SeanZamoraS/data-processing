package com.pluralsight.loops;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Array;
import java.util.ArrayList;

public class Program
{
    public static void main()
    {
        ArrayList<Person> people = createArrayList();

        for(Person person : people)
        {
            System.out.println(person.getFullName());
        }
    }

    public static ArrayList<Person> createArrayList()
    {
        ArrayList<Person> people = new ArrayList<Person>();

        try
        {
            FileReader fileReader = new FileReader("people.csv");
            BufferedReader bufferedReader = new BufferedReader(fileReader);

            bufferedReader.readLine(); //eat the first line yummy

            String line = bufferedReader.readLine(); //load the first line

            //ArrayList<Person> people = new ArrayList<Person>();

            while(line != null)
            {
                String[] splitLine = line.split("\\|");
                String firstName = splitLine[0];
                String lastName = splitLine[1];
                int age = Integer.parseInt(splitLine[2]);

                Person currentPerson = new Person(firstName, lastName, age);
                people.add(currentPerson);

                line = bufferedReader.readLine();
            }
            bufferedReader.close();
            fileReader.close();
        }
        catch (Exception e)
        {
            System.out.println("Bruh");
        }
        return people;
    }
}