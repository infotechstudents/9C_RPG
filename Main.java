import java.util.Scanner;

public class Main {

    static int currentQuest = 0;

    static void Calculate()
    {
    }

    static int Calculate1(int b)
    {
      int result = 0;
      result += b;
      return result;
    }

    static float Calculate2()
    {
      float result = 0.0f;
      return result;
    }

    static Boolean isItTrue()
    {
      return true;
    }


    public static void main(String[] args) {

        Calculate();
        Quest[] quests = {
            new Quest(0,"Kill Goblin",1, 50),
            new Quest(1,"Find Treasure",0, 100)
        };

        Scanner input = new Scanner(System.in);

        String button = "";

         while (currentQuest < quests.length) {

            System.out.println("Press A to Left / Press D to Right");

            button = input.nextLine();

            if (button == "A") {

                quests[currentQuest].showQuest();

                currentQuest++;

            } 
             else if (button == "D") 
            {
                  quests[currentQuest].showQuest();
                  
            }else  System.out.println("Wrong button!");

        }




        

        for(int i=0;i<quests.length;i++)
        {
         System.out.println(quests[i].name);

        }

        
        System.out.println("All quests completed!");
        
        input.close();
    }
}