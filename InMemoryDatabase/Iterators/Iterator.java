package InMemoryDatabase.Iterators;

public interface Iterator<T> {
  boolean hasNext();   // returns true if there are more elements to iterate over, false otherwise
  T next();            // returns the next element in the iteration and advances the iterator to the next position
}