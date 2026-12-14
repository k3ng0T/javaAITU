import java.util.Scanner;

public class Task1 {
  public static void main(String[] args){
    Scanner inpt = new Scanner(System.in);
    
    int size,tmp,tst;tst=0;tmp=0;
    size=inpt.nextInt();
    int[] lockers=new int[size];
    for(int i=0;i<size;i++){tmp=inpt.nextInt();if(tmp<100&&tmp>0){lockers[i]=tmp;}else{tst=1;}}
    if(tst==1){System.out.println("Error");}else{for(int i=0;i<size;i++){System.out.println("Locker "+(i+1)+" is: "+lockers[i]);}}
    
    inpt.close();
  }
}