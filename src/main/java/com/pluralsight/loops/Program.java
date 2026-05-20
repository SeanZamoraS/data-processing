package com.pluralsight.loops;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Scanner;

public class Program
{
    static Scanner input = new Scanner(System.in);

    public static void main()
    {
        ArrayList<Person> people = createArrayList();

        for(Person person : people)
        {
            System.out.println(person.getFullName());
        }

        System.out.println(calculateAverageAgeLoop(people));
        System.out.println(calculateLowestAgeLoop(people));
        System.out.println(calculateHighestAgeLoop(people));

        Person searchedPerson = searchByNameLoop(people);
        System.out.println(searchedPerson.getFullName() + ", Age: " + searchedPerson.getAge());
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

    public static int calculateAverageAgeLoop(ArrayList<Person> people)
    {
        int age = 0;
        int count = 0;
        for(Person currentPerson : people)
        {
            age += currentPerson.getAge();
            count++;
        }
        return age/count; //integer, rounds. this is ok for now
    }

    public static int calculateLowestAgeLoop(ArrayList<Person> people)
    {
        int age = 0;

        for(int i = 0; i < people.size(); i++)
        {
            if(i == 0)
            {
                age = people.get(0).getAge();
                continue;
            }
            if(people.get(i).getAge() < age)
            {
                age = people.get(i).getAge();
            }
        }
        return age;
    }

    public static int calculateHighestAgeLoop(ArrayList<Person> people)
    {
        int age = 0;

        for(int i = 0; i < people.size(); i++)
        {
            if(i == 0)
            {
                age = people.get(0).getAge();
                continue;
            }
            if(people.get(i).getAge() > age)
            {
                age = people.get(i).getAge();
            }
        }
        return age;
    }

    public static Person searchByNameLoop(ArrayList<Person> people)
    {
        System.out.println("Enter a name to search (first or last): ");
        String userInput = input.nextLine();

        Person searchedPerson = new Person();

        boolean isFound = false;

        for(Person currentPerson : people)
        {
            if(currentPerson.getFullName().toLowerCase().contains(userInput.toLowerCase()))
            {
                searchedPerson = currentPerson; //will always match to the last person in the list
                                                //that has a match... this is ok for now.
                isFound = true;
            }

            if (!isFound)
            {
                searchedPerson.setFirstName("PERSON NOT");
                searchedPerson.setLastName("FOUND");
            }
        }
        return searchedPerson;
    }
}