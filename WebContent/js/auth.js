let currentUser = null;

function checkAuth() {
    return fetch('/api/auth/me').then(r => {
        if (!r.ok) {
            window.location.href = 'login.html';
            return null;
        }
        return r.json();
    }).then(user => {
        if(user) {
            currentUser = user;
            updateNavbar();
            applyRBAC();
        }
        return user;
    });
}

function updateNavbar() {
    const navUl = document.querySelector('.navbar-nav');
    if (!navUl) return;

    let rolesStr = currentUser.roles.map(r => r.name).join(', ');

    // Add User Info and Logout button
    const li = document.createElement('li');
    li.className = 'nav-item dropdown ms-3';
    li.innerHTML = `
        <a class="nav-link dropdown-toggle text-white fw-bold" href="#" role="button" data-bs-toggle="dropdown">
            <i class="bi bi-person-circle me-1"></i> ${currentUser.firstName} (${rolesStr})
        </a>
        <ul class="dropdown-menu dropdown-menu-end">
            <li><a class="dropdown-item text-danger" href="#" onclick="logout()"><i class="bi bi-box-arrow-right me-2"></i>Esci</a></li>
        </ul>
    `;
    navUl.appendChild(li);
}

function logout() {
    fetch('/api/auth/logout', { method: 'POST' }).then(() => {
        window.location.href = 'login.html';
    });
}

function applyRBAC() {
    const isAdmin = currentUser.roles.some(r => r.name === 'AMMINISTRATORE');
    const isAccountant = currentUser.roles.some(r => r.name === 'AMMINISTRATIVO');

    // Process Navbar Links
    const personsLink = document.querySelector('a.nav-link[href="persons.html"]');
    const transLink = document.querySelector('a.nav-link[href="transactions.html"]');

    if (personsLink && !isAdmin) personsLink.parentElement.style.display = 'none';
    if (transLink && !isAdmin && !isAccountant) transLink.parentElement.style.display = 'none';

    // Process Home Page Cards
    const personsCard = document.querySelector('.card-custom[onclick*="persons.html"]');
    const transCard = document.querySelector('.card-custom[onclick*="transactions.html"]');

    if (personsCard && !isAdmin) personsCard.parentElement.style.display = 'none';
    if (transCard && !isAdmin && !isAccountant) transCard.parentElement.style.display = 'none';

    // Process "Add" Forms
    const addForms = document.querySelectorAll('.card:has(form)');

    if (isAdmin) {
        return; // Admin sees all forms
    }

    addForms.forEach(formCard => {
        if (formCard.querySelector('#addTransactionForm') && isAccountant) {
            return; // Accountant sees add transaction form
        }
        formCard.style.display = 'none';
    });
}

// Automatically check auth on page load
document.addEventListener('DOMContentLoaded', () => {
    checkAuth().then(() => {
        if (!currentUser) return;
        const isAdmin = currentUser.roles.some(r => r.name === 'AMMINISTRATORE');
        const isAccountant = currentUser.roles.some(r => r.name === 'AMMINISTRATIVO');

        if (typeof loadPersons === "function" && isAdmin) loadPersons();
        if (typeof loadProjects === "function") loadProjects();
        if (typeof loadTransactions === "function" && (isAdmin || isAccountant)) loadTransactions();
    });
});
