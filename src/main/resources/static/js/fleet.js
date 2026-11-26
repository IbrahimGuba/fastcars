// Filters the vehicle cards already on the page (price, body type, transmission).
// Fine for a small fleet. Searching by city and dates is done on the server.
const cards = document.querySelectorAll(".car-card");
const slider = document.getElementById("max-rate");
const rateLabel = document.getElementById("rate-value");
const countLabel = document.getElementById("result-count");
const noResults = document.getElementById("no-results");
const boxes = document.querySelectorAll(".filters input[type=checkbox]");

// The slider's top end is the most expensive car shown
slider.max = Math.max(...[...cards].map(card => Number(card.dataset.rate)));
slider.value = slider.max;

// Values of the ticked boxes with this name, e.g. ["SUV", "Van"]
function checked(name) {
    return [...document.querySelectorAll(`input[name=${name}]:checked`)].map(box => box.value);
}

function applyFilters() {
    const categories = checked("category");
    const transmissions = checked("transmission");
    let visible = 0;

    cards.forEach(card => {
        // Nothing ticked in a group means "no restriction"
        const show = Number(card.dataset.rate) <= Number(slider.value)
            && (categories.length === 0 || categories.includes(card.dataset.category))
            && (transmissions.length === 0 || transmissions.includes(card.dataset.transmission));
        card.hidden = !show;
        if (show) visible++;
    });

    rateLabel.textContent = "₦" + Number(slider.value).toLocaleString("en-US");
    slider.style.setProperty("--fill", (slider.value / slider.max * 100) + "%");
    countLabel.textContent = visible;
    noResults.hidden = visible > 0;
}

slider.addEventListener("input", applyFilters);
boxes.forEach(box => box.addEventListener("change", applyFilters));

document.getElementById("reset-filters").addEventListener("click", () => {
    boxes.forEach(box => box.checked = false);
    slider.value = slider.max;
    applyFilters();
});

applyFilters();