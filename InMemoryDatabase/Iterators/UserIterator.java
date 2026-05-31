package InMemoryDatabase.Iterators;

import java.util.List;

import InMemoryDatabase.Repository.UserRepository;
import InMemoryDatabase.Repository.UserRepositoryImpl;

public class UserIterator implements Iterator<List<String>> {
	 
  private UserRepository userRepository;

  int offset=0; // offset is the page number, starting from 0
  int limit=1; // number of records per page
  List<String> curr;  // current page data

  public UserIterator(int limit){
    this.userRepository= new UserRepositoryImpl(null);
    this.limit= limit;
    this.curr= userRepository.getUsers(limit, offset);
  }

	@Override
	public boolean hasNext() {
	
		return !curr.isEmpty();  // if the current page is empty, then there are no more pages to fetch
	}

	@Override
	public List<String> next() {
		List<String> res= curr;
    this.offset+= limit;  // move to the next page
    this.curr= userRepository.getUsers(limit, offset);  // fetch the next page data
    return res;
	}
}
