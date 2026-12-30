public abstract class Vehicle {
  private String brand;
  private int year;
  private Driver driver;
  protected final Engine engine=new Engine();

  protected Vehicle(String brand,int year){
    if(brand==null||brand.trim().isEmpty())throw new IllegalArgumentException("wrong brand");
    if(year<1)throw new IllegalArgumentException("wrong year");
    this.brand=brand.trim();this.year=year;
  }

  public void setDriver(Driver driver){this.driver=driver;}
  public abstract void startEngine();
  public abstract void stopEngine();

  public void displayInfo(){
    System.out.println(brand+", "+year);
    if(driver==null)System.out.println("Driver: not assigned");
    else driver.displayDriverInfo();
  }
}
