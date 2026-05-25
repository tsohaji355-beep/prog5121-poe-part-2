/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.registration1;


/**
 *
 * @author Kgomotso_Mohajane st10464068
 */
public class Login {
 
    private String firstName;
    private String lastName;
      private String cellPhoneNumber;
    // variables for checking login
    private String storedUserName;
    private String storedPassword;
   
   
    public Login(String fname, String lname)        {
        this.firstName = fname;
        this.lastName = lname;
    }
   
    public boolean checkUserName(String username)   {
        return username.contains("_") && username.length() <= 5;
    }
   
    public boolean checkPasswordComplexity(String password) {
        //password must be at least 8 characters, one capital lettar, one number, one special characters eg(!@#$%^&*?<>)
        boolean passwordOkay = false;
        boolean hasNumber = false;
        boolean hasCap = false;
        boolean hasChar =false;
        char current;
       
        if (password.length() >= 8)             {
            for (int i = 0; i < password.length(); i++)     {
                current = password.charAt(i);
               
                if (Character.isUpperCase(current))         {
                    hasCap = true;
                   
                }
           
                if  (Character.isDigit(current))            {
                    hasNumber = true;
                }
               
                if (!(Character.isLetterOrDigit(current)))   {
                    hasChar = true;
                }
            }
            if (hasNumber && hasCap && hasChar)           {
                passwordOkay = true;
            }
            return passwordOkay;
        }
        return false;
    }
   
    public boolean checkCellPhoneNumber(String number)          {
        //international number ( e.g. +27xxxxxxxxx)
        String regex = "^\\+\\d{11,13}$";
        return number.matches(regex);
       
    }
   
    public String registerUser(String userName, String password, String cellNumber, String fName, String lName)     {
        StringBuilder message = new StringBuilder();
        this.firstName = fName;
        this.lastName = lName;
           
    if (!checkUserName(userName))       {
        return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.";
    }
   
    message.append("username successfully captured.\n");
   
    if (!checkPasswordComplexity(password))     {
        return " password is not correctly formatted;( please ensure that the password contains at least eight characters, a capital letter, a number and special character. ): ";
    }
    message.append("password successfully captured.\n");
   
    if (!checkCellPhoneNumber(cellNumber))         {
        return "Cell phone number incorrectly formatted or does not contain international code.";
    }
    message.append("cellphone number successfully added.\n");
   
    this.storedUserName = userName;
    this.storedPassword = password;
    this.cellPhoneNumber = cellNumber;
   
    System.out.println(message.toString());
   
    return "Registration successful.";
   
}

public boolean loginUser(String username, String password)      {
    return username.equals(this.storedUserName) && password.equals(this.storedPassword);
}

public String returnLoginStatus(String userName, String password)   {
   if (loginUser(userName, password)) {
      Login.runMessagingMenu(); 
      
        return "Welcome" + this.firstName + " " + this.lastName + ", it is great to see you again.";
   } else {
       return "Username or password incorrect, please trKy again." ;

   }
   }


public static void runMessagingMenu() {
        java.util.Scanner input = new java.util.Scanner(System.in);
        java.util.ArrayList<Message> trackingArchive = new java.util.ArrayList<>();
        int globalMessageCounter = 0;
        boolean keepRunning = true;

        System.out.println("\nWelcome to QuickChat.");

        while (keepRunning) {
            System.out.println("\n--- Numeric Application Menu ---");
            System.out.println("1) Send Messages");
            System.out.println("2) Show recently sent messages");
            System.out.println("3) Quit");
            System.out.print("Select an option: ");
            
            int menuChoice = -1;
            if (input.hasNextInt()) {
                menuChoice = input.nextInt();
                input.nextLine(); // Clear buffer
            } else {
                input.nextLine(); 
                System.out.println("Invalid entry. Please use numbers 1-3.");
                continue;
            }

            switch (menuChoice) {
                case 1:
                    System.out.print("How many messages do you wish to enter? ");
                    int totalTargetCount = input.nextInt();
                    input.nextLine(); // Clear buffer

                    for (int i = 0; i < totalTargetCount; i++) {
                        System.out.println("\n--- Entry Setup for Message [" + (i + 1) + "] ---");
                        System.out.print("Enter Recipient Cell Number: ");
                        String cell = input.nextLine();
                        System.out.print("Enter Short Message Body: ");
                        String body = input.nextLine();

                        //  model object
                        Message msg = new Message(globalMessageCounter, cell, body);

                        System.out.println("-> Length status: " + msg.validateMessageLength());
                        System.out.println("-> Recipient format check: " + msg.checkRecipientCell());

                        System.out.println("\nOptions for message management:");
                        System.out.println("1 - Send Message\n2 - Disregard Message\n3 - Store Message");
                        System.out.print("Choice: ");
                        int flowAction = input.nextInt();
                        input.nextLine(); // Clear buffer

                        System.out.println(msg.SentMessage(flowAction));

                        if (flowAction == 1) {
                            trackingArchive.add(msg);
                            globalMessageCounter++;
                            
                            // Displays details in exact assignment requested order
                            System.out.println("\n--- Dispatch Metrics Confirmation ---");
                            System.out.println("Message ID: " + msg.getMessageId());
                            System.out.println("Message Hash: " + msg.getMessageHash());
                            System.out.println("Recipient: " + msg.getRecipient());
                            System.out.println("Message: " + msg.getMessageText());
                        }
                    }
                    // Requirement 6: total displayed
                    System.out.println("\n>>> Batch Ended. Total Messages Dispatched: " + Message.returnTotalMessagess(globalMessageCounter) + " <<<");
                    break;

                case 2:
                    System.out.println("Coming Soon.");
                    break;

                case 3:
                    keepRunning = false;
                    System.out.println("Exiting Application. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Choose a valid menu item.");
            }
        }
    }
}

  




