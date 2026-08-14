function loadProjects(){
    fetch('/api/projects').then(r=>r.json()).then(d=>{
        const tb=document.getElementById('projectsTableBody');
        tb.innerHTML='';
        d.forEach(p=>{
            let badgeClass = 'bg-secondary';
            if(p.status === 'ATTIVO') badgeClass = 'bg-success';
            if(p.status === 'COMPLETATO') badgeClass = 'bg-primary';
            if(p.status === 'IN_PAUSA') badgeClass = 'bg-warning text-dark';

            tb.innerHTML+=`<tr><td>${p.id}</td><td class="fw-bold">${p.name}</td><td><span class="badge ${badgeClass}">${p.status||'N/D'}</span></td><td class="text-muted">${p.description||'<span class="fst-italic">-</span>'}</td></tr>`;
        });
    }).catch(e => console.error("Error loading data", e));
}
document.getElementById('addProjectForm').onsubmit=e=>{
    e.preventDefault();
    fetch('/api/projects',{
        method:'POST',
        headers:{'Content-Type':'application/json'},
        body:JSON.stringify({
            name:document.getElementById('name').value,
            description:document.getElementById('description').value,
            status:document.getElementById('status').value,
            startDate:new Date().toISOString().split('T')[0]
        })
    }).then(()=>{
        document.getElementById('addProjectForm').reset();
        loadProjects();
    });
};
window.onload=loadProjects;
