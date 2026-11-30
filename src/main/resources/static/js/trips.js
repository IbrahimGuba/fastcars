// "Keep trip" closes the inline cancel confirmation
document.querySelectorAll('[data-keep-trip]').forEach(function (button) {
    button.addEventListener('click', function () {
        button.closest('details').open = false;
    });
});