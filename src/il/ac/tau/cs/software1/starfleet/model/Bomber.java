package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A bomber: a large and heavy battleship, with technicians that maintain its weapons.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class Bomber extends myAbstractBattleship {
	private final int numberOfTechnicians;
	private static final int BASE_MAINTENANCE_COST = 5000;
	private static final int constant_for_math = 10;
	public Bomber(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers, List<Weapon> weapons, int numberOfTechnicians) {
		super(name, commissionYear, maximalSpeed, crewMembers, weapons);
		this.numberOfTechnicians = numberOfTechnicians;
		// TODO (Question 2): implement
	}



	@Override
	public int getAnnualMaintenanceCost() {
		int one = getWeaponsCost() * (constant_for_math - this.getNumberOfTechnicians()) / constant_for_math;
		return one + BASE_MAINTENANCE_COST;
	}



	// The number of technicians on the ship (between 0 and 5)
	public int getNumberOfTechnicians() {
		return numberOfTechnicians;
	}
	@Override 
	public String toString() {
		return super.toString() 
		+ "\n\tNumberOfTechnicians=" + getNumberOfTechnicians(); 

		
	}
}
