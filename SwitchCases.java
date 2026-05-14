
package switchcases;

import java.util.Scanner;


public class SwitchCases {
static int option;

    static void Sunday() 
    {
        System.out.println("Go to church");
    }

    static void Monday() 
    {
        System.out.println("Go to the gym");
    }

    static void Tuesday() 
    {
        System.out.println("Go do the groceries");
    }

    static void Wednesday() 
    {
        System.out.println("Go to work");
    }

    static void Thursday() 
    {
        System.out.println("Go to the zoo");
    }

    static void Friday() 
    {
        System.out.println("Go to a party");
    }

    static void Saturday() 
    {
        System.out.println("Go to the mall");
    }

static void CaptureDay() 
    {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter 1 for Sunday");
        System.out.println("Enter 2 for Monday");
        System.out.println("Enter 3 for Tuesday");
        System.out.println("Enter 4 for Wednesday");
        System.out.println("Enter 5 for Thursday");
        System.out.println("Enter 6 for Friday");
        System.out.println("Enter 7 for Saturday");
        option = s.nextInt();
    }

static void Display() 
    {
        switch(option) 
        {
            case 1:
                Sunday();
                break;
            case 2:
                Monday();
                break;
            case 3:
                Tuesday();
                break;
            case 4:
                Wednesday();
                break;
            case 5:
                Thursday();
                break;
            case 6:
                Friday();
                break;
            case 7:
                Saturday();
                break;
        }
    }

    
    public static void main(String[] args) {
      CaptureDay();
      Display();
    }
    
}
