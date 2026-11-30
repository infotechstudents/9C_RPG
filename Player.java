
public class Player {
    String name;
    int health = 100;
    // gold;
    // experience;

    // set every data through constructor
    public Player(String name) 
    {
        this.name = name;
    }

    public void showStats() 
    {
        System.out.println("Name: " + name);
    }


    
    public void takeDamage(int damage) 
    {

    }
}

