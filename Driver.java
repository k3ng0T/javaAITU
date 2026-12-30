public class Driver {
  private String name,licenseNumber;

  public Driver(String name,String licenseNumber){
    if(name==null||name.trim().isEmpty())throw new IllegalArgumentException("wrong name");
    if(licenseNumber==null||licenseNumber.trim().isEmpty())throw new IllegalArgumentException("wrong license number");
    this.name=name.trim();this.licenseNumber=licenseNumber.trim();
  }

  public void displayDriverInfo(){
    System.out.println("Driver: "+name+", license "+licenseNumber);
  }
}
