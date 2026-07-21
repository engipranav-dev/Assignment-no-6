import java.util.Scanner;
class calculator{
  
  public static void main (String args[]){
    Scanner sc = new Scanner(System.in);
    int a,b;
   
    System.out.println("Give first input");
    a = sc.nextInt();
    System.out.println("Give second input");
    b = sc.nextInt();
    System.out.println( "Enter your operstor:\n1 -> +\n2 -> -\n3 -> *\n4 -> /");
    char c = sc.next().charAt(0); 

    switch ( c ){
      case  '+':
      System.out.println((a+b));
      break;

      case '-':
      System.out.println( (a-b));
      break;

      case '*':
      System.out.println((a*b));
      break;

      case '/':
      System.out.println( (a/b));
      break;

      default:
      System.out.println(" invalid  operator");
        

    }  
    
  }
  
}
