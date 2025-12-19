package h2;

import java.util.ArrayList;

public class Bus {
	
		 public ArrayList<Passenger> passengers;

		 public Bus() {
		 passengers = new ArrayList<>();
		 }

		 public void enterBus(Passenger p) {
		 passengers.add(p);
		 }

		 public void exitBus() {
		 for (int i = 0; i < passengers.size(); i++) {
		 Passenger p = passengers.get(i);
		 if (p.visited == p.planned) {
		 passengers.remove(i);
		 i--;
		 	}
		 }
		 	}

		 public void nextStop(Passenger[] boarding) {
		 for (int i = 0; i < passengers.size(); i++) {
		 passengers.get(i).visited++;
		 }

		 exitBus();

		 for (int i = 0; i < boarding.length; i++) {
		 passengers.add(boarding[i]);
		 	}
		 }

		 public void nextStop() {
		 for (int i = 0; i < passengers.size(); i++) {
		 passengers.get(i).visited++;
		 }

		 exitBus();
		 		}

		 public ArrayList<Passenger> findPassengersWithoutTickets() {
		 ArrayList<Passenger> removed = new ArrayList<>();

		 for (int i = 0; i < passengers.size(); i++) {
		 if (!passengers.get(i).ticket) {
		 removed.add(passengers.get(i));
		 passengers.remove(i);
		 i--;
		 	}
		 }

		 return removed;
		 	}

		 public void transferPassengers(Bus otherBus, String[] passengerNames) {

		 for (int i = 0; i < passengers.size(); i++) {
		 Passenger p = passengers.get(i);

		 for (int j = 0; j < passengerNames.length; j++) {
		 if (p.name.equals(passengerNames[j])) {
		 otherBus.enterBus(p);
		 passengers.remove(i);
		 i--;
		 break;
		 			}
		 		}
		 	}
		 }
}

