public class Locker {
  private int number,size;
  private Student owner;

  public Locker(int number, int size){
    if(number<1)throw new IllegalArgumentException("wrong locker number");
    if(size<1||size>100){throw new IllegalArgumentException("a locker size must be 1-100");}
    this.number=number;this.size=size;
  }

  public int getNumber(){return number;}
  public int getSize(){return size;}
  public Student getOwner(){return owner;}
  public boolean isFree(){return owner==null;}

  public void put(Student student){
    if(student==null)throw new IllegalArgumentException("wrong student");
    if(!isFree())throw new IllegalArgumentException("locker is occupied");
    if(student.getBagSize()>size)throw new IllegalArgumentException("bag is too big");
    if(student.getLocker()!=null)throw new IllegalArgumentException(student.getName()+" already has a locker");
    owner=student;
    owner.setLocker(this);
  }

  public void take(){
    if(isFree()){throw new IllegalArgumentException("locker is free");}
    Student tmp=owner;
    owner=null;tmp.setLocker(null);
  }

  public int getEmptySpace(){
    if(isFree())return size;
    return size-owner.getBagSize();
  }

  public String info(boolean report){
    String s="Locker "+number+" ("+size+" l): ";
    if(isFree())return s+"free";
    s+=owner.getName()+", bag "+owner.getBagSize()+" l";
    if(report){s+=", empty "+getEmptySpace()+" l";}
    return s;
  }
}
