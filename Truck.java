public class Truck extends Vehicle {
  private double capacity;
  private int numAxles;

  public Truck(String brand,int year,double capacity,int numAxles){
    super(brand,year);
    if(!Double.isFinite(capacity)||capacity<=0)throw new IllegalArgumentException("wrong capacity");
    if(numAxles<2)throw new IllegalArgumentException("wrong number of axles");
    this.capacity=capacity;this.numAxles=numAxles;
  }

  @Override
  public void startEngine(){engine.start("Truck");}

  @Override
  public void stopEngine(){engine.stop("Truck");}

  @Override
  public void displayInfo(){
    super.displayInfo();
    System.out.println("Capacity: "+capacity+" t, axles: "+numAxles);
  }
}
