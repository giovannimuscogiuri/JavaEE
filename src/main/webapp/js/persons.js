function loadPersons(){
    fetch('/api/persons').then(r=>r.json()).then(d=>{
        const tb=document.getElementById('personsTableBody');
        tb.innerHTML='';
        d.forEach(p=>{
            let roleId = p.roles && p.roles.length > 0 ? p.roles[0].id : 2;

            // Only admins should see the table based on auth.js, but let's be safe
            let selectHTML = `
                <select class="form-select form-select-sm" onchange="updateRole(${p.id}, this.value)">
                    <option value="1" ${roleId == 1 ? 'selected' : ''}>👑 AMMINISTRATORE</option>
                    <option value="2" ${roleId == 2 ? 'selected' : ''}>👤 UTENTE</option>
                    <option value="3" ${roleId == 3 ? 'selected' : ''}>💶 AMMINISTRATIVO</option>
                </select>
            `;

            tb.innerHTML+=`<tr>
                <td>${p.id}</td>
                <td class="fw-medium">${p.firstName}</td>
                <td class="fw-medium">${p.lastName}</td>
                <td class="text-muted">${p.email||'<span class="fst-italic">Non specificata</span>'}</td>
                <td>${selectHTML}</td>
            </tr>`;
        });
    }).catch(e => console.error("Error loading data", e));
}

function updateRole(personId, newRoleId) {
    fetch('/api/persons?id=' + personId + '&roleId=' + newRoleId, {
        method: 'PUT'
    }).then(r => {
        if(r.ok) {
            alert('Ruolo aggiornato con successo');
            loadPersons();
        } else {
            alert('Errore durante l\'aggiornamento del ruolo');
        }
    });
}

document.getElementById('addPersonForm').onsubmit=e=>{
    e.preventDefault();
    fetch('/api/persons',{
        method:'POST',
        headers:{'Content-Type':'application/json'},
        body:JSON.stringify({
            firstName:document.getElementById('firstName').value,
            lastName:document.getElementById('lastName').value,
            email:document.getElementById('email').value,
            password:document.getElementById('password').value,
            roleId:document.getElementById('roleId').value,
            joinedDate:new Date().toISOString().split('T')[0]
        })
    }).then(()=>{
        document.getElementById('addPersonForm').reset();
        loadPersons();
    });
};
