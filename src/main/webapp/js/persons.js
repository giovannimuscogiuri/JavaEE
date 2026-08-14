function loadPersons(){
    fetch('/api/persons').then(r=>r.json()).then(d=>{
        const tb=document.getElementById('personsTableBody');
        tb.innerHTML='';
        d.forEach(p=>{
            tb.innerHTML+=`<tr><td>${p.id}</td><td class="fw-medium">${p.firstName}</td><td class="fw-medium">${p.lastName}</td><td class="text-muted">${p.email||'<span class="fst-italic">Non specificata</span>'}</td></tr>`;
        });
    }).catch(e => console.error("Error loading data", e));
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
            joinedDate:new Date().toISOString().split('T')[0]
        })
    }).then(()=>{
        document.getElementById('addPersonForm').reset();
        loadPersons();
    });
};
window.onload=loadPersons;
