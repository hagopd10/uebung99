package h2;

public class H2_main {
	public static void main(String[] args) {

		 Bus busA = new Bus();
		 Bus busB = new Bus();

		 Passenger p1 = new Passenger("Anna", 2, true);
		 Passenger p2 = new Passenger("Ben", 1, true);
		 Passenger p3 = new Passenger("Clara", 2, false);

		 busA.enterBus(p1);
		 busA.enterBus(p2);
		 busA.enterBus(p3);

		 busA.nextStop();

		 String[] names = {"Anna", "Clara"};
		 busA.transferPassengers(busB, names);
		 }
}
