package Collection;

import java.util.ArrayList;

public class Arraylist2 {
 public static void main(String[] args) {
	ArrayList<String> name = new ArrayList<String>();
	ArrayList<String> game = new ArrayList<String>();
	
	name.add("tcs");
	name.add("tcs12");
	name.add("tcs34");
	name.add("tcs56");
    
	game.add("wwe");
	game.add("cricket");
	
	System.out.println(name);
	System.out.println(game);
	
	game.addAll(name);
	System.out.println(game);
	game.retainAll(name);
	System.out.println(game);
	
	game.removeAll(name);
	System.out.println(game);
	
	
 }
}