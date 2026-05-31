package InMemoryDatabase.serices;

import java.util.List;

import InMemoryDatabase.Iterators.Iterator;
import InMemoryDatabase.Iterators.UserIterator;
import InMemoryDatabase.Repository.UserRepositoryImpl;

public class UserService {
  private UserRepositoryImpl userRepositoryImpl;

  private Iterator<List<String>> userIterator;

  public UserService(UserRepositoryImpl userRepositoryImpl){
    this.userRepositoryImpl= userRepositoryImpl;
    this.userIterator= new UserIterator(10);  // initialize the iterator with a limit of 10 records per page
  }

  public void getUsersOnPlatform(int limit, int offset){
    /**
     * 1. Here the service layer has to keep track of current offset
     * 2. Whenever this pagination is req., we need to maintain the offset there
     * 3. We don't know when to stop..? we need to write the custom logic to stop the pagination when we have reached the end of the data 
     */

    while (userIterator.hasNext()) {
         List<String> users= userIterator.next();
          System.out.println(users);
    } 
  }
}
