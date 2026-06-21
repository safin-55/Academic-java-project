import Entity.*;
public class TeamOperations {

    //transfer player
    public boolean transferPlayerFromTo(Team from, Team to, String name){
        if(from.searchByName(name)){
            to.insert(from.getByName(name));
            from.removeByName(name);
            return true;
        }
        else return false;
    }

    public boolean getPlayerByName(Team a,String s){
        if(a.getByName(s) != null){return true;}
        else return false;
    }
}
