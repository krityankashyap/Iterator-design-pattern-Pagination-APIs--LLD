package InMemoryDatabase;
import java.util.ArrayList;
import java.util.List;

public class InMemoryDatabase {

  private List<String> Users= new ArrayList<>();

  public void seedUser(){
    for(int i=1; i<1000; i++){
      Users.add("User "+ i);
    }
  }

  public List<String> getUser(){
    return Users;
  }  
  
}
