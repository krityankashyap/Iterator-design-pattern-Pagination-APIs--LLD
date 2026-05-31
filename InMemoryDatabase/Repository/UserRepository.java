package InMemoryDatabase.Repository;

import java.util.List;

public interface UserRepository {

  List<String> getUsers(int limit, int offset);  
} 