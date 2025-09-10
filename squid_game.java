package training;

public class squid_game {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int command[]= {1,1,0,1,0};
		String lights="RGRGG";
		for(int i=0;i<command.length;i++) {
			if(command[i]==1 && lights.charAt('R')) {
				System.out.println("player"+(i+1)+":Eliminated");
			}
			else {
				System.out.println("player"+(i+1)+":Safe");
			}
		}

	}

}
