package File;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

import Entity.Date;
import Entity.Player;

public class ManageIo {

    public ArrayList <String> gTeams(){
        try {
            Scanner sc = new Scanner(new File("./File/teams.txt"));
            
            ArrayList <String> t = new ArrayList<>();
            
            while (sc.hasNextLine()) {
                t.add(sc.nextLine());
            }
            sc.close();
            return t;
        }
        catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
            return null;
        }
    }

    public void LoadPlayers(){
        try {
            Scanner sc = new Scanner(new File("./File/players.txt"));
            ArrayList <Player> p = new ArrayList<>();
            
            while (sc.hasNextLine()) {
                String line = sc.nextLine();

                String cols[] = line.split(";");

                // Player(String name,int age,String nation,double salary,Date joiningdate,double agreement,int jerseyNo,String position,String leg,double height,String prevClub,int goal,int id)

                //id;name;age;nation;salary;agreement;jersey no;position;leg;height;prev club;goal;current team
                Player player;

                player=new Player(cols[1] , Integer.parseInt(cols[2]), cols[3],Double.parseDouble(cols[4]),new Date(1, 1, 2000), Double.parseDouble(cols[5]),Integer.parseInt(cols[6]),cols[7],cols[8],Double.parseDouble(cols[9]),cols[10],Integer.parseInt(cols[11]),Integer.parseInt(cols[0]));
            }
            sc.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
            System.out.println("file not found");
        }
    }

}
