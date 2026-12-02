/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		Warrior[] warr = new Warrior[100];
		Wizard[] wiz = new Wizard[100];
		int wizCount = 0;
		int warCount = 0;
		//round one... fig
		
		for(int z = 0; z < 100 -1; z++){
			System.out.println("round " + (z + 1));
			warr[z] = new Warrior("blob");
			Warrior one = warr[z];
			wiz[z] = new Wizard("bob");
			Wizard One = wiz[z];
			while(true){
				if (one.isDead() == true){
					System.out.println(one + " died");
					break;
					wizCount++;
				
				}
				else if(One.isDead() == true){
					System.out.println(One + " died");
					break;
					warCount++;
				}
				One.attack(one);
				one.isDead();
				one.attack(One);
				One.isDead();
				System.out.println();
			}
			

		}
		if (wizCount > warCount){
			System.out.println("wizards won");
		}
		else if(warCount > wizCount){
			System.out.println("Warriors won");
		}
		

		
		

	}
}
