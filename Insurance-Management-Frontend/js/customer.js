if (!getToken()) {
    window.location.href = "index.html";
}

loadCustomers();

async function loadCustomers() {
    try {
        const customers = await apiRequest("/customers");
        const tableBody = document.getElementById("customerTableBody");
        const role = localStorage.getItem("role");
        tableBody.innerHTML = "";

        customers.forEach(customer => {

            let actions = `<button onclick="editCustomer(${customer.id})">Edit</button>`;

            if(role === "ADMIN"){
                actions += `<button onclick="deleteCustomer(${customer.id})">Delete</button>`;
            }

            tableBody.innerHTML += `
                <tr>
                    <td>${customer.id}</td>
                    <td>${customer.firstName}</td>
                    <td>${customer.lastName}</td>
                    <td>${customer.email}</td>
                    <td>${customer.phoneNumber}</td>
                    <td>${customer.dob}</td>
                    <td>${customer.accountStatus ? "Active" : "Inactive"}</td>
                    <td>${actions}</td>
                </tr>
            `;
        });

    } catch (error) {
        alert(error.message);
    }
}

function showForm() {
    document.getElementById("customerForm").style.display = "block";
    document.getElementById("formTitle").innerHTML = "Add Customer";
    document.querySelector("button[onclick='saveCustomer()']").style.display = "inline-block";
    document.querySelector("button[onclick='updateCustomer()']").style.display = "none";
    clearForm();
}

function hideForm() {
    document.getElementById("customerForm").style.display = "none";
}

function clearForm() {
    document.getElementById("customerId").value = "";
    document.getElementById("firstName").value = "";
    document.getElementById("lastName").value = "";
    document.getElementById("email").value = "";
    document.getElementById("phoneNumber").value = "";
    document.getElementById("dob").value = "";
    document.getElementById("accountStatus").value = "true";
}

async function saveCustomer() {
    const customer = {
        firstName: document.getElementById("firstName").value,
        lastName: document.getElementById("lastName").value,
        email: document.getElementById("email").value,
        phoneNumber: document.getElementById("phoneNumber").value,
        dob: document.getElementById("dob").value,
        accountStatus: document.getElementById("accountStatus").value === "true"
    };

    try {
        await apiRequest("/customers", "POST", customer);
        alert("Customer Added Successfully.");
        hideForm();
        loadCustomers();
    } catch (error) {
        alert(error.message);
    }

}

async function editCustomer(id) {
    try {
        const customer = await apiRequest("/customers/" + id);
        showForm();
        document.getElementById("formTitle").innerHTML = "Update Customer";
        document.querySelector("button[onclick='saveCustomer()']").style.display = "none";
        document.querySelector("button[onclick='updateCustomer()']").style.display = "inline-block";
        document.getElementById("customerId").value = customer.id;
        document.getElementById("firstName").value = customer.firstName;
        document.getElementById("lastName").value = customer.lastName;
        document.getElementById("email").value = customer.email;
        document.getElementById("phoneNumber").value = customer.phoneNumber;
        document.getElementById("dob").value = customer.dob;
        document.getElementById("accountStatus").value = customer.accountStatus.toString();
    } catch (error) {
        alert(error.message);
    }

}

async function updateCustomer() {
    const id = document.getElementById("customerId").value;
    const customer = {
        firstName: document.getElementById("firstName").value,
        lastName: document.getElementById("lastName").value,
        email: document.getElementById("email").value,
        phoneNumber: document.getElementById("phoneNumber").value,
        dob: document.getElementById("dob").value,
        accountStatus: document.getElementById("accountStatus").value === "true"
    };

    try {
        await apiRequest("/customers/" + id, "PUT", customer);
        alert("Customer Updated Successfully.");
        hideForm();
        loadCustomers();
    } catch (error) {
        alert(error.message);
    }

}

async function deleteCustomer(id) {
    const role = localStorage.getItem("role");

    if (role !== "ADMIN") {
        alert("Only ADMIN can delete customers.");
        return;
    }

    if (!confirm("Are you sure you want to delete this customer?")) {
        return;
    }

    try {
        await apiRequest("/customers/" + id, "DELETE");
        alert("Customer Deleted Successfully.");
        loadCustomers();
    } catch (error) {
        alert(error.message);
    }
}

function logout() {
    removeToken();
    localStorage.removeItem("role");
    window.location.href = "index.html";

}

