import java.util.ArrayList;

public class Test {
    public static void main(String[] args) {
        Player p1=new Player("Mustapha", "Senior", "Algerian"); 
        Player p2=new Player("Karim", "Senior", "Turkish");
        
        ArrayList<Player> tenisplayers=new ArrayList<>(); 
        tenisplayers.add(new Player("Ahmed", "Senior", "Algerian")); 
        tenisplayers.add(new Player("Ali", "Senior", "Egyptian")); 
        tenisplayers.add(new Player("Kamel", "Junior", "Tunisian")); 
        tenisplayers.add(new Player("Yahia", "Junior", "Italian"));

        ArrayList<Player> boxeplayers=new ArrayList<>(); 
        boxeplayers.add(p1); 
        boxeplayers.add(p2); 

        Combat bx=new Boxe("Boxe", boxeplayers, 11, 3 );   
        bx.OutOfRingPinalty();     
        //bx.KoTermination();     
        Boxe bxe=new Boxe("Boxe", boxeplayers, 11, 3);

        bxe.KoTermination();   
        System.out.println(bxe.getPlayer().get(0).getPlayerName());   
        System.out.println(bxe.getPlayer().get(1).getPlayerName());

        IndividualGame tn=new Tennis("Tennis",tenisplayers,3,60 );

        //tn.displayBallSize();     
        Tennis tns=new Tennis("Tennis",tenisplayers,3,60 );

        tns.displayBallSize();

        ArrayList<Player> bktplayer= tenisplayers;

        Game bskt=new BasketBall("Basketball",bktplayer,60, 6 );

        //bskt.displayBallSize();

        BallBased bsk=new BasketBall("Basketball",bktplayer,60, 6 );     
        bsk.displayBallSize();    
        //bsk.penaltyFeetTouch();
    }
}
