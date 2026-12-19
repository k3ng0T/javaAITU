import java.util.Scanner;

public class Main {
  private static LockerRoom start(){
    int[] size={10,20,20,30,50,80};
    LockerRoom room=new LockerRoom(size.length);
    for(int i=0;i<size.length;i++){room.addLocker(size[i]);}
    return room;
  }

  public static void main(String[] args){
    Scanner inpt = new Scanner(System.in);
    LockerRoom room=start();
    while(inpt.hasNextLine()){
      String s=inpt.nextLine().trim();
      if(s.isEmpty())continue;
      String[] a=s.split("\\s+");
      try{
        if(a[0].matches("-?[0-9]+")){
          int size=Integer.parseInt(a[0]);
          if(size<1)throw new IllegalArgumentException("wrong capacity");
          if(a.length==1&&inpt.hasNextLine()){a=(s+" "+inpt.nextLine().trim()).split("\\s+");}
          if(a.length-1!=size)throw new IllegalArgumentException("wrong number of sizes");
          LockerRoom tmp=new LockerRoom(size);
          for(int i=1;i<=size;i++){tmp.addLocker(Integer.parseInt(a[i]));}
          room=tmp;
          System.out.println(room.status(false));
        }else if(a[0].equals("put")&&a.length==3){
          Student student=new Student(a[1],Integer.parseInt(a[2]));
          System.out.println(room.put(student));
        }else if(a[0].equals("take")&&a.length==2){System.out.println(room.take(a[1]));}
        else if(a[0].equals("where")&&a.length==2){System.out.println(room.where(a[1]));}
        else if(s.equals("status")){System.out.println(room.status(false));}
        else if(s.equals("report")){System.out.println(room.status(true));}
        else if(a[0].equals("day")&&a.length==2){
          LockerRoom tmp=start();
          System.out.println(tmp.day(a[1]));
          room=tmp;
        }else if(s.equals("exit")){break;}
        else{System.out.println("Error: wrong command");}
      }catch(NumberFormatException e){System.out.println("Error: wrong number");}
      catch(IllegalArgumentException e){System.out.println("Error: "+e.getMessage());}
    }
    inpt.close();
  }
}
