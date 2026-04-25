package testingCustom;

public class CustomTesting {
	
	  public static void main(String args[]) {
		  calci c=new calci();
		  int result=c.add(1,1);
		  if(result==2) {
		  System.out.println("module working");
		  }else {
			  System.out.println("module not working");
		  }
	  

}
}