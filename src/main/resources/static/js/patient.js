document.getElementById("appointmentForm")
    .addEventListener("submit", bookAppointment);

function bookAppointment(event) {
    event.preventDefault(); // 🔥 VERY IMPORTANT

    const doctorId = document.getElementById("doctorId").value;
    const date = document.getElementById("date").value;

    fetch("/appointments/book", {
        method: "POST",
        headers: {
            "Content-Type": "application/json",
            "Authorization": "Bearer " + localStorage.getItem("token")
        },
        body: JSON.stringify({
            doctorId: doctorId,
            date: date
        })
    })
    .then(res => {
        if (!res.ok) throw new Error("Booking failed");
        return res.json();
    })
    .then(data => {
        alert("Appointment booked successfully");
        window.location.href = "/patient.html"; // or another page
    })
    .catch(err => {
        console.error(err);
        alert("Error booking appointment");
    });
}
