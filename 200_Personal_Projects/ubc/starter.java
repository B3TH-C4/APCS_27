/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("are you bored? yes/no");
		String ys = sc.nextLine();
		int point = 0;
		int oppo = 0;
		if(ys == yes){
			while (true){

				Scanner sc = new Scanner(System.in);
				System.out.println("Welcome to the jiu jitsu competition.  you have 6 minutes. your round is starting in 3... 2... 1... ");
				ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
       			final int[] secondsRemaining = {6 * 60}; // 360 seconds

        		scheduler.scheduleAtFixedRate(() -> {
            		if (secondsRemaining[0] > 0) {
                	int minutes = secondsRemaining[0] / 60;
                	int seconds = secondsRemaining[0] % 60;
                	secondsRemaining[0]--;
            		} else {
                		System.out.println("00:00 - Time is up!");
                		scheduler.shutdown();
						if (point > oppo){
							System.out.println("you won with a total of " + point + " points");
				
            			}	
        			}, 0, 1, 
				}TimeUnit.SECONDS);
			
				System.out.println("choose a number from 1 - 3 for your move");
				int move1 = sc.nextInt();
				if(move1==1){
					System.out.pritnln("you... arm dragged your oppenent");
					System.out.print("did it work?");
					int work = (int) (Math.random()*(2-1) + 1);
					if (work == 1){
						System.out.println(" Yes.");
						System.out.println("you then take their back and drag them to the ground and manage to get your hooks int (+6 points). what does your oppenent do in return?");
						points += 6;
						int opp = (int) (Math.random()*(3-1) + 1);
						if (oppm == 1){
							System.out.println("they ")
						}
						else if(oppm == 2){

						}
						else if(oppm == 3){

						}
					}
					else{
						System.out.println(" No.").
						System.out.println("your opponent dodges your arm drag and takes a shot for your legs and you get taken down (opponrnt gains 2 points)")
						int opp1 = (int) (Math.random()*(3-1) + 1);
						if (oppmo == 1){

						}
						else if(oppmo == 2){

						}
						else if(oppmo == 3){

						}
					}
				
				}
				else if(move1 == 2){
					System.out.pritnln("you... pulled guard (sitting on your bum while your opponent is standing)");
					int opp2 = (int) (Math.random()*(3-1) + 1);
					if (oppmo1 == 1){

					}
					else if(oppmo == 2){

					}
					else if(oppmo == 3){

					}
				}
				else if(move1 == 3){
					System.out.pritnln("you... wait for your opponent to do a move first");
					int opp3 = (int) (Math.random()*(3-1) + 1);
					if (oppmo3 == 3){
					
					}
					else if(oppmo3 == 2){

					}
					else if(oppmo3 == 3){

					}
				}

			}


		
		}
	}

		
}

