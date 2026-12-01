/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		
		Warrior[] warriors = new Warrior[100];
		Wizard[] wizards = new Wizard[100];

		for(int i = 0; i<100; i++){
			warriors[i] = new Warrior();
			wizards[i] = new Wizard();
		}

		int warriorIndex = 0;
		int wizardIndex = 0;

		while(warriorIndex<100 && wizardIndex<100){
			wizards[wizardIndex].attack(warriors[warriorIndex]);
			if(warriors[warriorIndex].isDead()){
				warriorIndex++;
			}
			else{
				warriors[warriorIndex].attack(wizards[wizardIndex]);
				if(wizards[wizardIndex].isDead()){
					wizardIndex++;
				}
			}
		}

		if(warriorIndex==100){
			System.out.println("Wizards won with " + (100-wizardIndex) + " left in their army.");
		}
		else{
			System.out.println("Warriors won with " + (100-warriorIndex) + " left in their army.");
		}

	}
}
