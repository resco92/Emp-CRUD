function validateEmployee() {
	var firstName = document.getElementById("firstName").value.trim();
	var lastName = document.getElementById("lastName").value.trim();
	var position = document.getElementById("position").value.trim();
	var salary = document.getElementById("salary").value.trim();
	var location = document.getElementById("location").value.trim();

	var firstNameError = document.getElementById("firstNameError");
	var lastNameError = document.getElementById("lastNameError");
	var positionError = document.getElementById("positionError");
	var salaryError = document.getElementById("salaryError");
	var locationError = document.getElementById("locationError");

	var salaryNumber = Number(salary);
	var returnValue = true;

	

	if (firstName === "" || firstName.length > 13) {
		firstNameError.style.visibility = "visible";
		returnValue = false;
	} else {
		firstNameError.style.visibility = "hidden";
	}
	
	if (lastName === "" || lastName.length > 13) {
		lastNameError.style.visibility = "visible";
		returnValue = false;
	} else {
		lastNameError.style.visibility = "hidden";
	}
	
	if (position === "" || position.length > 15) {
		positionError.style.visibility = "visible";
		returnValue = false;
	} else {
		positionError.style.visibility = "hidden";
	}
	
	if (salary === "" || salaryNumber > 5000 ) {
		salaryError.style.visibility = "visible";
		returnValue = false;
	} else {
		salaryError.style.visibility = "hidden";
	}
	
	if (location === "" || location.length > 30) {
		locationError.style.visibility = "visible";
		returnValue = false;
	} else {
		locationError.style.visibility = "hidden";
	}
	
	return returnValue;
	
	
}
