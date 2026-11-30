

public class Quest {
    int id;
    String name;
    String description;
    int reward;
    int nextQuest;


    Quest(int id, String name, int nextQuest, int reward) {
        this.id = id;
        this.name = name;
        this.reward = reward;
        this.nextQuest = nextQuest;
    }

    void showQuest() {
        System.out.println(name + " - " + 
        reward + " gold");
    }

    
}
