/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.neighbourhoodreset;

import java.util.Scanner;

/**
 *
 * @author DYICT
 */
//BASE CLASS
class Program{
    private  String programName;
    private  String description;

    //CONSTRUCTOR
    Program(String programName, String description){
        this.programName = programName;
        this.description = description;
    }
    //GET METHOD
    public String getProgramName(){
        return programName;
    }
    //GET METHOD
    public String getDescription(){
        return description;
    }
    //METHOD
    public void run(){
        System.out.println("\nTHIS PROGRAM IS DESIGNED FOR TEENS AGED 13-18 IN MIND, BUT ANYONE CAN JOIN.");
    }
}

//FIRST CHILD CLASS
class HealingProgram extends Program{
    private String feeling, cause;
    private boolean tookDrugs;

    private String[] suggestions = {
            "Poetry: Can help express your feelings and clear your mind.",
            "Music: Listening to calm music can soothe anxiety and lift your mood.",
            "Jogging: Go for a jog to release endorphins that improve your emotional state.",
            "Talk to a social worker: They will provide professional support and guidance."
    };

    //CONSTRUCTOR
    HealingProgram(){
        super("HEALING PROGRAM",
                "The HEALING PROGRAM supports emotional healing through reflecting on your struggles and exploring how you are feeling.\nYOU ARE NOT ALONE HERE.");
        //this.feeling = feeling;
       // this.cause = cause;
        //this.tookDrugs = tookDrugs;
    }

    //GET METHOD
    public String getFeeling(){
        return feeling;
    }

    //GET METHOD
    public String getCause(){
        return cause;
    }

    //GET METHOD
    public boolean getTookDrugs(){
        return tookDrugs;
    }

    //OVERRIDING RUN METHOD FROM SUPERCLASS
    @Override
    public void run(){
        super.run();
        System.out.println("\n---Welcome To The " + getProgramName() + "!---");
        System.out.println("\n" + getDescription());
    }

    //METHOD
    public void reflection(){
        Scanner scan = new Scanner(System.in);

        System.out.print("\nHow are we feeling today?: ");
        feeling = scan.nextLine();

        System.out.println("\nREMEMBER TO TAKE A DEEP BREATH. THIS IS A SAFE PLACE FOR YOU!!");

        System.out.print("\nWhat is causing you to feel this way?: ");
        cause = scan.nextLine();

        System.out.print("\nDid you take any drugs to cope with this feeling? true/false: ");
        boolean tookDrugs = scan.nextBoolean();

        if(tookDrugs){
            System.out.println("\nThanks for sharing.You are not alone in this.");
            System.out.println("Taking substances as means to cope with stress and struggles is common, And healing is possible.");

            System.out.println("\nHERE ARE SOME SUGGESTIONS TO HELP YOU:");

            for (int i = 0; i < suggestions.length; i++){
                System.out.println("- " + suggestions[i]);
            }

        } else{
            System.out.println("You are doing amazing! Keep nurturing your healthy habits through:");
            System.out.println("\n-Journal Your Thoughts");
            System.out.println("-Practice Mindfulness");
            System.out.println("-Engage In Physical Activities");
            System.out.println("-Explore Creative Outlets");
            System.out.println("-Spend Time With Supportive Friends And Family");
            System.out.println("---DON'T FORGET TO PRAY!!---");
        }
    }
}

//SECOND CHILD CLASS
class HabitProgram extends Program{
    private int goalDays;
    private int dayCount;

    String[] habitTip = {
            "On a piece of paper, write about your day or how you are feeling.",
            "Reflect on what you wrote",
            "Pause and breathe",
            "Review your writing for patterns or triggers",
            "Set intentions or goals",
            "Close the session with a positive note or affirmation",
            "List things you are grateful for today.",
            "Reflect on why you appreciate these things.",
            "Express Gratitude to Others(Write a thank-you note, send a message, or verbally tell someone you appreciate them.)",
            "Set Intentions(Use gratitude as a foundation to set positive intentions or goals for the day or week.)",
            
    };

    //CONSTRUCTOR
    HabitProgram() {
        super("HABIT PROGRAM",
                "This program helps you build healthy routines that support your mental, emotional, and physical well-being.");
        //this.goalDays = goalDays;
        //this.dayCount = dayCount;
    }

    //GET METHOD
    public int getGoalDays() {
        return goalDays;
    }

    //GET METHOD
    public int getDayCount() {
        return dayCount;
    }

    @Override
    public void run(){
        super.run();
        System.out.println("\nWelcome To The " + getProgramName() + "!");
        System.out.println(getDescription());
    }

    //METHOD
    public void startHabit(){
        Scanner scanner = new Scanner(System.in);
        while (true){
            System.out.println("\n--CHOOSE A HABIT TO COMMIT TO---");
            System.out.println("1. Journaling");
            System.out.println("2. Gratitude");
            System.out.println("3.Exit");

            //Asking for choice
            System.out.print("Enter your choice [1-4]: ");
            int choice = scanner.nextInt();

            if (choice == 1){
                System.out.println("\n---YOU HAVE CHOSEN JOURNALING---");
                
                //Asking for goalDays
                System.out.print("\nHow many DAYS are you commiting to this habit?: ");
                goalDays = scanner.nextInt();
                System.out.println("You are on DAY 1 of " + goalDays + " DAYS");
                    for (int i = 0; i < 6; i++){
                        System.out.println("\n." + habitTip[i]);
                    }
                }
                if (choice == 2){
                    System.out.println("\n---YOU HAVE CHOSEN GRATITUDE---");
                    
                    //Asking for goalDays
                    System.out.print("\nHow many days are you commiting to this habit?: ");
                    goalDays = scanner.nextInt();
                    System.out.println("You are on DAY 1 of " + goalDays + " DAYS");
                    for (int i = 6; i < 10; i++){
                        System.out.println("\n." + habitTip[i]);
                    }
                }
                
                if(choice == 3){
                    System.out.println("You have chosen to exit the program.");
                    break;
                }
        }
    }
}

//THIRD CHILD CLASS
class EducationalProgram extends Program{
    //ARRAY
    String[] facts = {
            "Using drugs to cope can lead to addiction - a long-term brain condition that is hard to reverse.",
            "Teen brains are still developing, and drug use can permanently affect memory, focus, and mood.",
            "Many drugs sold on the street are mixed with dangerous substances - you never really know what you are taking.",
            "Drugs may numb the pain short-term, but they often create deeper problems like isolation; anxiety and debt.",
            "Most people who recover from addiction say they started using out of curiosity or peer pressure-not because they wanted to be addicted."
    };

    //ARRAY
    String[] sideEffects = {
            "Loss of focus and poor memory.",
            "Increased anxiety and depression.",
            "Sudden mood swings and aggression.",
            "Damage to vital organs like liver, lungs, or heart.",
            "Paranoia or hallucinations.",
            "Addiction-needing more to feel the same effect.",
            "Isolation from friends and family.",
            "Legal consequences (arrest , criminal record)",
            "Decline in school or work performance.",
            "Sudden weight loss or gain, and sleep problems."
    };

    //ARRAY
    String[] avoidance = {
            "If someone offers you drugs, you can say: 'I'm good, I have stuff to do tomorrow', keep it simple and firm",
            "Surround yourself with people who respect your boundaries and your goals.",
            "Remember: it's okay to walk away from a friend group if they pressure you into doing something that doesn't feel right.",
            "Not everyone is using, social media makes it seem like 'everyone is doing it, but that is not true.",
            "Ask yourself: 'Does this decision help or harm my future?' That question alone can keep you safe in high-pressure moments."
    };

    //CONSTRUCTOR
    EducationalProgram() {
        super("EDUCATIONAL PROGRAM",
                "This program is designed to give you honest, real-world facts\nabout drug use and mental health.");
    }

    @Override
    public void run(){
        super.run();
        System.out.println("\nWelcome To The " + getProgramName() + "!");
        System.out.println("\n" +getDescription());
    }

    //METHOD
    public void starLesson(){
        Scanner scan2 = new Scanner(System.in);

        while (true){
            System.out.println("WHAT WOULD YOU LIKE TO DO?");
            System.out.println("1.Read on facts");
            System.out.println("2.Read on side effects");
            System.out.println("3.Avoidance");
            System.out.println("4.Exit");

            System.out.print("Choose an option (1-3): ");
            int choice = scan2.nextInt();

            if (choice == 1){
                for(int i = 0; i < facts.length; i++){
                    System.out.println("- " +facts[i]);
                }
            } else if (choice == 2) {
                for(int i = 0; i < sideEffects.length; i++){
                    System.out.println("- " +sideEffects[i]);
                }
            }else if(choice == 3) {
                for(int i = 0; i < avoidance.length; i++){
                    System.out.println("- " +avoidance[i]);
                }
            }else {
                System.out.println("You have chosen to leave the program.");
                break;
            }
           // scan2.close();
           // break;
        }
    }
}

public class NeighbourhoodReset {

    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);

        //ASKING USER FOR THEIR NAME
        System.out.print("Enter your name: ");
        String name = input.nextLine();

        //ASKING USER FOR THEIR AGE
        System.out.print("How old are you?: ");
        int age = input.nextInt();

       while (true){
           System.out.println("\n---Welcome To NEIGHBOURHOOD RESET " + name + " You are currently " + age + " years old---");
           System.out.println("1. HEALING PROGRAM");
           System.out.println("2. HABIT PROGRAM");
           System.out.println("3. EDUCATIONAL PROGRAM");
           System.out.println("4. EXIT");
           System.out.print("\nPLEASE CHOOSE AN OPTION [1-4]: ");
           int choice = input.nextInt();

           //try{
               //choice = Integer.parseInt(input.nextInt());
               switch(choice){
                   case 1:
                       HealingProgram heal = new HealingProgram();
                       heal.run();
                       heal.reflection();
                       break;
                   case 2:
                        HabitProgram habit = new HabitProgram();
                        habit.run();
                        habit.startHabit();
                        break;
                   case 3:
                       EducationalProgram edu = new EducationalProgram();
                       edu.run();
                       edu.starLesson();
                       break;
                   case 4:
                        System.out.println("YOU HAVE CHOSEN TO EXIT.");
                         //input.close();
                        return;
                   default:
                       System.out.println("invalid choice");
                           
            }
       }
      
    }
}
