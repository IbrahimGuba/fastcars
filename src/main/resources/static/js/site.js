// Close the user dropdown when the visitor clicks anywhere else on the page
document.addEventListener("click", (event) => {
    const menu = document.querySelector(".user-menu");
    if (menu && !menu.contains(event.target)) {
        menu.removeAttribute("open");
    }
});