import java.util.Scanner;
class ZooManagement{

     ZooManagement(){
         this.nbrCages = 20;
         this.ZooName = "my zoo" ;
     }

     void talk (){
         System.out.println("################                 ###########           ############           ###########\n"+
                             "###############                ###########             ##########             ##########\n"+
                             "############################   ###########  ########  ###########  #########  ##########\n"+
                             "##########################   #############  #########  ##########  #########  ###########\n"+
                             "########################   ###############  #########  ##########  #########  ###########\n"+
                             "######################   #################  #########  ##########  #########  ###########\n"+
                             "####################   ###################  #########  ##########  #########  ###########\n"+
                             "##################                ########             ##########             ###########\n"+
                             "###############                   #########           ############           ############\n"
                 );
         System.out.println(this.ZooName+" comporte "+this.nbrCages+" cages");
     }

     void set_name (String name){
         this.ZooName = name;
     }
     void set_nbrCages(int nbrCages){
         this.nbrCages = nbrCages;
     }
    int nbrCages ;
    String ZooName ;
}

public class Main {
    public static void main(String[] args) {
        ZooManagement zoo = new ZooManagement();
        zoo.talk();

        Scanner input = new Scanner(System.in);
        String name = "";
        int number = -1;

        while (name.isEmpty()){

        System.out.print("Entrez le nom du zoo : ");
        name = input.nextLine();
        }

        while (number < 0) {
            System.out.print("Entrez le nom nombre de cage dans votre zoo : ");
            number = input.nextInt();
        }

        zoo.set_name(name);
        zoo.set_nbrCages(number);

        zoo.talk();
    }
}