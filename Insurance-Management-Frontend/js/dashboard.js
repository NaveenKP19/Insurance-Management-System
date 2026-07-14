const token = getToken();

if (!token) {
    window.location.href = "index.html";
}

const role = localStorage.getItem("role");
document.getElementById("welcomeUser").innerHTML = "Welcome, " + role;

function logout() {
    removeToken();
    localStorage.removeItem("role");
    window.location.href = "index.html";
}