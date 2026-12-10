abstract class Subject 
{
  private List<Observer> observers = new ArrayList<Observer>();
  public void addObserver(Observer o) { observers.add(o); }
  // (A) notifyObservers method goes here

  public void notifyObservers()
  {
    for (Observer observer : observers)
    {
        observer.update();
    }
  }
}