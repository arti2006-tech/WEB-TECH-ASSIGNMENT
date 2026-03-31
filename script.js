document.getElementById("myForm").addEventListener("submit", function(event) {
    event.preventDefault();

    let name = document.getElementById("name").value;
    let email = document.getElementById("email").value;
    let password = document.getElementById("password").value;
    let message = document.getElementById("message");

    if (name === "" || email === "" || password === "") {
        message.style.color = "red";
        message.innerText = "All fields are required!";
    } else if (password.length < 6) {
        message.style.color = "red";
        message.innerText = "Password must be at least 6 characters!";
    } else {
        message.style.color = "green";
        message.innerText = "Form submitted successfully!";
    }
});