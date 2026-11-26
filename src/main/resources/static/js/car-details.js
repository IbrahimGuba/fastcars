// Works out the number of days and the total price on the vehicle page.
// The server must repeat this calculation when it saves a booking: never trust the browser's total.
const form = document.getElementById("booking-form");
const start = form.elements.startDate;
const end = form.elements.endDate;
const dailyRate = Number(form.dataset.rate);
const MS_PER_DAY = 24 * 60 * 60 * 1000;

// Returns a yyyy-mm-dd date n days after the given yyyy-mm-dd date
function addDays(dateString, n) {
    const date = new Date(dateString);
    date.setDate(date.getDate() + n);
    return date.toISOString().split("T")[0];
}

// Business rule: days = return date minus start date, so 5 Jan to 6 Jan is 1 day
function updateTotal() {
    const days = Math.round((new Date(end.value) - new Date(start.value)) / MS_PER_DAY);
    const validDays = days > 0 ? days : 0;   // empty or backwards dates give 0
    document.getElementById("days").textContent = validDays;
    document.getElementById("total").textContent = "₦" + (validDays * dailyRate).toLocaleString("en-US");
}

// Cannot start in the past, and must return at least a day after starting
const today = new Date().toISOString().split("T")[0];
start.min = today;
end.min = addDays(today, 1);

start.addEventListener("change", () => {
    if (start.value) {
        end.min = addDays(start.value, 1);
        if (end.value < end.min) end.value = "";   // the old return date is no longer valid
    }
    updateTotal();
});
end.addEventListener("change", updateTotal);

// Quick pick buttons set the return date N days after the start date
document.querySelectorAll("[data-days]").forEach(button => {
    button.addEventListener("click", () => {
        if (!start.value) start.value = today;
        end.min = addDays(start.value, 1);
        end.value = addDays(start.value, Number(button.dataset.days));
        updateTotal();
    });
});