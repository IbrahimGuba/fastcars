// Live search for admin lists: a row hides when its data-search text does not contain what was typed
const filterInput = document.querySelector('[data-filter-input]');

if (filterInput) {
    const rows = document.querySelectorAll('[data-filter-row]');
    const counter = document.querySelector('[data-filter-count]');

    filterInput.addEventListener('input', function () {
        const term = filterInput.value.trim().toLowerCase();
        let shown = 0;

        rows.forEach(function (row) {
            const matches = row.dataset.search.includes(term);
            row.hidden = !matches;
            if (matches) shown++;
        });

        if (counter) counter.textContent = shown + ' shown';
    });
}

// A form with data-confirm asks "OK?" before sending (used by the Remove buttons)
document.querySelectorAll('form[data-confirm]').forEach(function (form) {
    form.addEventListener('submit', function (event) {
        if (!confirm(form.dataset.confirm)) event.preventDefault();
    });
});

// A dialog drawn by the server opens straight away. Closing it (Esc key) returns to the list page
document.querySelectorAll('dialog[data-open-on-load]').forEach(function (dialog) {
    dialog.showModal();
    dialog.addEventListener('close', function () {
        window.location.href = dialog.dataset.closeUrl;
    });
});