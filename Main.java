public class Main {
  public static void main(String[] args){
    Car car=new Car("Toyota",2020,4,"petrol");
    Motorcycle bike=new Motorcycle("Yamaha",2022,false);
    Truck truck=new Truck("Volvo",2019,12.5,3);

    Driver dias=new Driver("Dias","KZ1024");
    Driver aliya=new Driver("Aliya","KZ2048");
    // Dias drives both the car and the truck.
    car.setDriver(dias);
    bike.setDriver(aliya);
    truck.setDriver(dias);

    Vehicle[] vehicles={car,bike,truck};
    for(int i=0;i<vehicles.length;i++){
      Vehicle tmp=vehicles[i];
      if(i>0)System.out.println();
      tmp.startEngine();
      tmp.displayInfo();
      tmp.stopEngine();
    }
  }
}
