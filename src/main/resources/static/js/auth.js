async function login() {

    const email = document.getElementById("email").value;
    const password = document.getElementById("password").value;
    const role = document.getElementById("role").value;

    const response = await fetch("/auth/login", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ email, password })
    });

    if (response.ok) {
        const token = await response.text();
        localStorage.setItem("token", token);

        // ✅ ROLE BASED REDIRECT
        if (role === "ADMIN") {
            window.location.href = "/admin.html";
        } else if (role === "DOCTOR") {
            window.location.href = "/doctor.html";
        } else {
            window.location.href = "/patient.html";
        }
    } else {
        document.getElementById("error").innerText = "Invalid Credentials";
    }
}
