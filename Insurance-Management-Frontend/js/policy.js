if (!getToken()) {
    window.location.href = "index.html";
}

loadPolicies();

async function loadPolicies() {

    try {
        const policies = await apiRequest("/policies");
        const tableBody = document.getElementById("policyTableBody");
        const role = localStorage.getItem("role");

        tableBody.innerHTML = "";

        policies.forEach(policy => {

            let actions = `<button onclick="editPolicy(${policy.policyNumber})">Edit</button>`;

            if (role === "ADMIN") {
                actions += `<button onclick="deletePolicy(${policy.policyNumber})">Delete</button>`;
            }

            tableBody.innerHTML += `
                <tr>
                    <td>${policy.policyNumber}</td>
                    <td>${policy.policyName}</td>
                    <td>${policy.policyType}</td>
                    <td>${policy.amount}</td>
                    <td>${policy.coverageTerm}</td>
                    <td>${policy.startDate}</td>
                    <td>${policy.associatedCustomerId}</td>
                    <td>${actions}</td>
                </tr>
            `;
        });

    } catch (error) {
        alert(error.message);
    }

}

function showForm() {
    document.getElementById("policyForm").style.display = "block";
    document.getElementById("formTitle").innerHTML = "Add Policy";
    document.querySelector("button[onclick='savePolicy()']").style.display = "inline-block";
    document.querySelector("button[onclick='updatePolicy()']").style.display = "none";
    clearForm();

}

function hideForm() {
    document.getElementById("policyForm").style.display = "none";
}

function clearForm() {
    document.getElementById("policyNumber").value = "";
    document.getElementById("policyName").value = "";
    document.getElementById("policyType").value = "";
    document.getElementById("amount").value = "";
    document.getElementById("coverageTerm").value = "";
    document.getElementById("startDate").value = "";
    document.getElementById("associatedCustomerId").value = "";

}

async function savePolicy() {

    const policy = {

        policyName: document.getElementById("policyName").value,
        policyType: document.getElementById("policyType").value,
        amount: Number(document.getElementById("amount").value),
        coverageTerm: document.getElementById("coverageTerm").value,
        startDate: document.getElementById("startDate").value,
        associatedCustomerId: Number(document.getElementById("associatedCustomerId").value)

    };

    try {

        await apiRequest("/policies", "POST", policy);
        alert("Policy Added Successfully.");
        hideForm();
        loadPolicies();
    } catch (error) {

        alert(error.message);

    }

}

async function editPolicy(policyNumber) {

    try {

        const policy = await apiRequest("/policies/" + policyNumber);
        showForm();
        document.getElementById("formTitle").innerHTML = "Update Policy";
        document.querySelector("button[onclick='savePolicy()']").style.display = "none";
        document.querySelector("button[onclick='updatePolicy()']").style.display = "inline-block";

        document.getElementById("policyNumber").value = policy.policyNumber;
        document.getElementById("policyName").value = policy.policyName;
        document.getElementById("policyType").value = policy.policyType;
        document.getElementById("amount").value = policy.amount;
        document.getElementById("coverageTerm").value = policy.coverageTerm;
        document.getElementById("startDate").value = policy.startDate;
        document.getElementById("associatedCustomerId").value = policy.associatedCustomerId;

    } catch (error) {

        alert(error.message);

    }

}

async function updatePolicy() {

    const policyNumber = document.getElementById("policyNumber").value;

    const policy = {

        policyName: document.getElementById("policyName").value,

        policyType: document.getElementById("policyType").value,

        amount: Number(document.getElementById("amount").value),

        coverageTerm: document.getElementById("coverageTerm").value,

        startDate: document.getElementById("startDate").value,

        associatedCustomerId: Number(document.getElementById("associatedCustomerId").value)

    };

    try {

        await apiRequest("/policies/" + policyNumber, "PUT", policy);
        alert("Policy Updated Successfully.");
      hideForm();
        loadPolicies();
    } catch (error) {
        alert(error.message);
    }

}

async function deletePolicy(policyNumber) {

    const role = localStorage.getItem("role");

    if (role !== "ADMIN") {
        alert("Only ADMIN can delete policies.");
        return;
    }

    if (!confirm("Are you sure you want to delete this policy?")) {
        return;
    }

    try {
        await apiRequest("/policies/" + policyNumber, "DELETE");
        alert("Policy Deleted Successfully.");
        loadPolicies();
    } catch (error) {
        alert(error.message);
    }
}

function logout() {
  removeToken();
    localStorage.removeItem("role");
    window.location.href = "index.html";
}
