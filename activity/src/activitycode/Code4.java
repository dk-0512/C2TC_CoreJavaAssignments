package activitycode;
class main{
	int x=20;
}
class demo extends main{
	int y=10;
}

public class Code4 {
	@Override
	public String toString() {
	    //System.out.println(x);  
	    return "x";
	}
	public static void main(String[] args) {
      main obj=new demo();
      System.out.println(obj.x);


	}

}
