package basic;

//child class provide the specific implementation from the parant class
//child class have the same method name,same return type,same parameter 
class Webbrowser{
	void renderpage() {
		System.out.println("web");
	}
}

class www extends Webbrowser{
	@Override 
	void renderpage() {
		System.out.println("web");
	}
}


class mosaic extends Webbrowser{
	@Override
	void renderpage(){
		System.out.println("mosaic");
	}
}

class netscape extends Webbrowser{
	@Override
	void renderpage(){
		System.out.println("Netscape");
	}
}

class Internetexplorer extends Webbrowser{
	@Override
	void renderpage(){
		System.out.println("InternetExplorer");
	}
}

class Operamini extends Webbrowser{
	@Override
	void renderpage(){
		System.out.println("Operamini");
	}
}

class Firebox extends Webbrowser{
	@Override
	void renderpage(){
		System.out.println("Firebox");
	}
}

class safari extends Webbrowser{
@Override
	void renderpage() {
		System.out.println("safari");
	}
}

class Chrome extends Webbrowser{
	@Override
	void renderpage() {
		System.out.println("chrome");
	}
}
public class overrides {
public static void main(String[] args) {
	
	 Webbrowser w=new www();
	 w.renderpage();
	
    Webbrowser m=new mosaic();
    m.renderpage();
    
    Webbrowser n=new netscape();
    n.renderpage();
	
    Webbrowser i=new Internetexplorer();
    i.renderpage();
    
    Webbrowser o=new Operamini();
	 o.renderpage();

	 Webbrowser f=new Firebox();
	 f.renderpage();
	 
	Webbrowser b=new Chrome();
    b.renderpage();
     
    Webbrowser c=new safari();
    c.renderpage();
    
    
      
    }
   } 
//o/p:
//web
//mosaic
//Netscape
//InternetExplorer
//Operamini
//Firebox
//chrome
//safari
//macha override represent the child class provide the specific implements of method already present in the parant class