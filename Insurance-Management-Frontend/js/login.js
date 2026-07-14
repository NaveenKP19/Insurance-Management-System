function login() {
    const role = document.getElementById("role").value;
    if (role === "") {
        alert("Please select role.");
        return;
    }
    const token = role === "ADMIN" ? "ADMIN123" : "AGENT123";
    saveToken(token);
    localStorage.setItem("role", role);
    window.location.href = "dashboard.html";
}