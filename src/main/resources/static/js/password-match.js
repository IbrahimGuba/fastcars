// Stops the form being sent when the two password fields differ.
// The server must check this too: this is only a convenience for the user.
const passwordField = document.getElementById("password");
const confirmField = document.getElementById("confirmPassword");

function checkMatch() {
    // Any message marks the field invalid and is shown by the browser; "" means valid
    confirmField.setCustomValidity(confirmField.value === passwordField.value ? "" : "Passwords do not match");
}

passwordField.addEventListener("input", checkMatch);
confirmField.addEventListener("input", checkMatch);