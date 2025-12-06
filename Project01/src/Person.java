/*
Phillip Casimir
CMP158
Project 01
*/

public class Person implements Comparable<Person> {

    // ----- Fields -----
    private String name;
    private int birthYear;

    // ----- Constructors -----    
    // Default
    public Person() { 
    	// name = "", birthYear = 0
        name = "";
        birthYear = 0;
    }

    // Overloaded
    public Person(String name, int birthYear) {
        this.name = name;
        this.birthYear = birthYear;
    }

    // ----- Getter/Accessors -----
    public String getName() {
        return name;
    }

    public int getBirthYear() {
        return birthYear;
    }

    // ----- Setters/Mutators -----
    public void setName(String name) {
        this.name = name;
    }

    public void setBirthYear(int year) {
        this.birthYear = year;
    }

    // ----- equals(Object) -----
    @Override
    public boolean equals(Object obj) {
        if (obj == null) { 
        	return false; 
    	}
        if (this == obj) {
        	return true; 
    	}
        
        if (obj instanceof Person) {
            Person otherPerson = (Person) obj;
            
            if (this.birthYear == otherPerson.birthYear) {
                if (this.name.equalsIgnoreCase(otherPerson.name)) {
                    return true;
                }
            }
        }
        
        return false;
    }

    // ----- toString() -----
    @Override
    public String toString() {
        return String.format("Person: Name: %30s | Birth Year: %4d",
                name, birthYear);
    }

    // ----- compareTo ----- (sort by birthYear)
    @Override
    public int compareTo(Person p) {
        return Integer.compare(this.birthYear, p.birthYear);
    }
}

