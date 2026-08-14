function loadTransactions(){
    fetch('/api/transactions').then(r=>r.json()).then(d=>{
        const tb=document.getElementById('transactionsTableBody');
        tb.innerHTML='';
        d.forEach(t=>{
            let badgeHTML = t.type==='INCOME'?'<span class="badge bg-success bg-opacity-75"><i class="bi bi-arrow-down-left-circle me-1"></i>ENTRATA</span>':'<span class="badge bg-danger bg-opacity-75"><i class="bi bi-arrow-up-right-circle me-1"></i>USCITA</span>';
            let amountClass = t.type==='INCOME'?'text-success fw-bold':'text-danger fw-bold';
            let amountSign = t.type==='INCOME'?'+':'-';

            tb.innerHTML+=`<tr>
                <td>${t.id}</td>
                <td class="text-muted">${t.transactionDate||'-'}</td>
                <td>${badgeHTML}</td>
                <td>${t.description}</td>
                <td class="text-end ${amountClass}">${amountSign} ${Number(t.amount).toFixed(2)}</td>
            </tr>`;
        });
    }).catch(e => console.error("Error loading data", e));
}
document.getElementById('addTransactionForm').onsubmit=e=>{
    e.preventDefault();
    fetch('/api/transactions',{
        method:'POST',
        headers:{'Content-Type':'application/json'},
        body:JSON.stringify({
            type:document.getElementById('type').value,
            amount:document.getElementById('amount').value,
            description:document.getElementById('description').value,
            transactionDate:new Date().toISOString().split('T')[0]
        })
    }).then(()=>{
        document.getElementById('addTransactionForm').reset();
        loadTransactions();
    });
};
window.onload=loadTransactions;
