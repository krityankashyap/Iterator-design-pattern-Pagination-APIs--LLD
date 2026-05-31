package InMemoryDatabase.Repository;

import java.util.List;

import InMemoryDatabase.InMemoryDatabase;

public class UserRepositoryImpl implements UserRepository {
  
  private InMemoryDatabase db;

  public UserRepositoryImpl(InMemoryDatabase db){
    this.db = db;
  }

  @Override
  public List<String> getUsers(int limit, int offset) {
    List<String> users= db.getUser();

    int start= (offset-1)*limit;   // start of the paginated data
    int end= Math.min(start + limit, users.size());   // end of the paginated data

     if(start > users.size()){
      return List.of(); // return empty list if offset is out of bounds
     }

    return users.subList(start, end);
  }
  
}
