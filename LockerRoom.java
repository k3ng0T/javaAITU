public class LockerRoom {
  private Locker[] lockers;
  private int count;

  public LockerRoom(int capacity){
    if(capacity<1)throw new IllegalArgumentException("wrong capacity");
    lockers=new Locker[capacity];
  }

  public void addLocker(int s){
    if(count==lockers.length){throw new IllegalArgumentException("room is full");}
    lockers[count]=new Locker(count+1,s);
    count+=1;
  }

  private Locker find(String name){
    for(int i=0;i<count;i++){
      Locker tmp=lockers[i];
      if(!tmp.isFree()&&tmp.getOwner().getName().equals(name))return tmp;
    }
    return null;
  }

  public String put(Student student){
    if(student==null)throw new IllegalArgumentException("wrong student");
    String name=student.getName();
    if(student.getLocker()!=null||find(name)!=null)return "Error: "+name+" already has a locker";
    Locker best=null;
    for(int i=0;i<count;i++){
      Locker tmp=lockers[i];
      if(tmp.isFree()&&tmp.getSize()>=student.getBagSize()){
        if(best==null||tmp.getSize()<best.getSize()){best=tmp;}
      }
    }
    if(best==null)return "Error: no free locker for "+name;
    best.put(student);
    return name+" -> locker "+best.getNumber()+" ("+best.getSize()+" l)";
  }

  public String take(String name){
    Locker tmp=find(name);
    if(tmp==null)return "Error: "+name+" has no locker";
    tmp.take();
    return name+" took the bag from locker "+tmp.getNumber();
  }

  public String where(String name){
    Locker tmp=find(name);
    if(tmp==null)return "Error: "+name+" has no locker";
    return name+": locker "+tmp.getNumber();
  }

  public String status(boolean report){
    int used=0,free=0,volume=0,bags=0;
    String s="";
    for(int i=0;i<count;i++){
      Locker tmp=lockers[i];
      if(i>0)s+="\n";
      s+=tmp.info(report);
      if(tmp.isFree()){free+=tmp.getSize();}
      else{
        used++;volume+=tmp.getSize();
        bags+=tmp.getOwner().getBagSize();
      }
    }
    if(report){
      s+="\nOccupied lockers: "+used+" of "+count;
      s+="\nFree volume: "+free+" l";
      s+="\nOccupied volume: "+volume+" l (bags "+bags+" l, empty "+(volume-bags)+" l)";
    }
    return s;
  }

  public String day(String code){
    if(code==null||!code.matches("[0-9]{6}"))throw new IllegalArgumentException("barcode must have 6 digits");
    String s="";
    for(int i=0;i<6;i++){
      int d=code.charAt(i)-'0';
      s+=put(new Student("S"+(i+1),(d+1)*5))+"\n";
    }
    s+=take("S2")+"\n"+take("S5")+"\n";
    s+=put(new Student("S7",40))+"\n";
    s+=put(new Student("S8",15))+"\n";
    return s+status(true);
  }
}
