public final class Student {
  private String name;
  private int bagSize;
  private Locker locker;

  public Student(String name,int bagSize){
    if(name==null||name.trim().isEmpty()){throw new IllegalArgumentException("wrong name");}
    this.name=name.trim();
    setBagSize(bagSize);
  }

  public void setBagSize(int size){
    if(size<1||size>100){throw new IllegalArgumentException("a bag must have 1-100 l");}
    if(locker!=null)throw new IllegalArgumentException("take the bag first");
    bagSize=size;
  }

  public void setLocker(Locker tmp){
    if(locker!=null&&locker.getOwner()==this)throw new IllegalArgumentException("take the bag first");
    if(tmp!=null&&tmp.getOwner()!=this)throw new IllegalArgumentException("wrong locker");
    locker=tmp;
  }

  public String getName(){return name;}
  public int getBagSize(){return bagSize;}
  public Locker getLocker(){return locker;}
}
