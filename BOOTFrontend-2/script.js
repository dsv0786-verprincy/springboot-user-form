document.getElementById("userForm").addEventListener("submit", async function(event) {
    event.preventDefault();
    const formData = {
        firstName: document.getElementById("firstName").value,
        lastName: document.getElementById("lastName").value,
        email: document.getElementById("email").value,
        contactNumber: document.getElementById("contactNumber").value,
        address: document.getElementById("address").value,
        city: document.getElementById("city").value,
        state: document.getElementById("state").value,
        country: document.getElementById("country").value
    };
    console.log("Form data submitted:", formData);

    try {
        const response = await fetch('http://localhost:8080/api/saveData', {
            method: 'POST',
            headers: { 'Content-Type':'application/json' },
            body: JSON.stringify(formData)
        });

        if (response.ok) {
            document.getElementById("success").innerText = "Data saved successfully 🤗😍";
            document.getElementById("userForm").reset();
        } else {
            alert("Error saving data. Please try again.");
        }
    } catch (error) {
        console.error("Error:", error);
        alert("Error saving data. Please try again.");
    }
});
