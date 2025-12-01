package h3;

public class H3_main {
	public static void main (String [] args){
		
		
		Mensch m = new Mensch ( "Elsa ", 2010);
		
		
		m.setName("Emilia");
		m.setGebJahr(2006);
		m.setAlter();
		
		System.out.println("Name "+ m.getName());
		System.out.println("GEburtsjahr " + m.getGebJahr());
		System.out.println("Alter "+ m.getAlter());
        
          
	}
}
