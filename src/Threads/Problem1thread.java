package Threads;

public class Problem1thread extends Thread {
	@Override
	public void run() {
		for(int i=0;i<10;i++) {
			System.out.println("Welcome");
			try {
				Thread.sleep(500);
			}
			catch(Exception e){
				e.printStackTrace();
			}
		}
		
	}
}
