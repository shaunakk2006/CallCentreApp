/*
*CallCentre.java
*author@S.Kirwan
*09/05/2024
*/
public class CallCentre{
	private String name;
	private String location;
	private String num;

	//constructor
	public CallCentre(){
		name = " ";
		location = " ";
		num = " ";
	}

	//setters one for every input
	public void setName(String name){
		this.name = name;
	}
	public void setLocation(String location){
		this.location = location;
	}
	public void setNum(String num){
		this.num = num;
	}
	//process
	public void compute(){
		//only allows location to be dublin
		String location = location.toLowerCase();
        if (locationLower.equals("dublin")) {
            location = "Perfect";
        } else {
            location = "Invalid";
        }


//if num is longer than 7 it is invalid
        if (num.length() > 7) {
            num = "Invalid number, too long";
        } else {
            num = "Valid";
        }
    }


	//getters
	public String getName(){
		return name;
	}
	public String getLocation(){
		return location;
	}
	public String getNum(){
		return num;
	}
}

