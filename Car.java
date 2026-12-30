public class Car extends Vehicle {
  private int doors;
  private String fuelType;

  public Car(String brand,int year,int doors,String fuelType){
    super(brand,year);
    if(doors<1)throw new IllegalArgumentException("wrong number of doors");
    if(fuelType==null||fuelType.trim().isEmpty())throw new IllegalArgumentException("wrong fuel type");
    this.doors=doors;this.fuelType=fuelType.trim();
  }

  @Override
  public void startEngine(){engine.start("Car");}

  @Override
  public void stopEngine(){engine.stop("Car");}

  @Override
  public void displayInfo(){
    super.displayInfo();
    System.out.println("Doors: "+doors+", fuel: "+fuelType);
  }
}
