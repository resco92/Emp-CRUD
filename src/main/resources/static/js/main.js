window.onload = redirectHome;

function redirectUrlPath(path) {
	axios.get(path)
		.then(response => {
			document.getElementById(`axiosLoadedIndex`).innerHTML = response.data;
		})
		.catch(error => {
			console.error(`Error loading home page:`, error);
		});
};


function redirectHome() {
	redirectUrlPath("/home");
}

function redirectEmployeeList() {
	redirectUrlPathWithScript("/employees");
}

function redirectAddEmployeeForm() {
	redirectUrlPath("/employees/add");
}

function redirectUpdateEmployee(employeeId) {
	redirectUrlPath("/employees/update/" + employeeId);
}


function saveEmployee() {
	var formData = new FormData(document.getElementById("employeeForm"));
	var serializedFormData = new URLSearchParams(formData).toString();
	if (validateEmployee()) {
		axios.post("http://localhost:8080/employees", serializedFormData)
			.then(() => {
				redirectEmployeeList();
			})

			.catch(() => {
				alert(`Failed!`);
			})
	}
}

function deleteEmployee(employeeId) {
	if (confirm("Are you sure you want to clear this employee?")) {
		axios.get("http://localhost:8080/employees/delete/" + employeeId)
			.then(() => {
				redirectEmployeeList();
			})

			.catch(() => {
				alert(`Failed!`);
			})
	}
};


function redirectUrlPathWithScript(path) {
	axios.get(path)
		.then(response => {
			var contentDiv = document.getElementById("axiosLoadedIndex");
			contentDiv.innerHTML = response.data;

			var scripts = contentDiv.querySelectorAll(`script`);
			scripts.forEach((oldScript) => {
				var newScript = document.createElement(`script`);
				newScript.type = `text/javascript`;
				if (oldScript.src) {
					newScript.src = oldScript.src;
				} else {
					newScript.textContent = oldScript.textContent;
				}
				document.body.appendChild(newScript);
				oldScript.parentNode.removeChild(oldScript);
			});
		})
		.catch(error => {
			console.error(`Error loading login page:`, error);
		});
};

