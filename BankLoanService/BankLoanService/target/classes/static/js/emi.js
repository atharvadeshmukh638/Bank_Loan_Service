(() => {
  const type = document.getElementById('loanType');
  const amount = document.getElementById('amount');
  const months = document.getElementById('months');
  const format = new Intl.NumberFormat('en-IN', { style: 'currency', currency: 'INR' });
  const set = (id, value) => { document.getElementById(id).textContent = value; };
  function refresh() {
    const d = type.options[type.selectedIndex]?.dataset;
    if (!d?.rate) {
      amount.min = '10000'; amount.max = '10000000'; months.min = '6'; months.max = '240';
      set('limits', 'Select a loan type to see limits.'); set('rate', '—');
      ['emi', 'interest', 'total'].forEach(id => set(id, '—')); return;
    }
    amount.min = d.min; amount.max = d.max; months.min = d.minMonths; months.max = d.maxMonths;
    set('limits', `${format.format(Number(d.min))} – ${format.format(Number(d.max))} | ${d.minMonths}–${d.maxMonths} months`);
    set('rate', `${d.rate}%`);
    const p = Number(amount.value), n = Number(months.value), r = Number(d.rate) / 1200;
    if (!amount.value || !months.value || !amount.validity.valid || !months.validity.valid || p <= 0 || n <= 0) {
      ['emi', 'interest', 'total'].forEach(id => set(id, '—')); return;
    }
    const raw = r === 0 ? p / n : p * r / -Math.expm1(-n * Math.log1p(r));
    const emi = Math.round(raw * 100) / 100;
    set('emi', format.format(emi)); set('total', format.format(emi * n)); set('interest', format.format(emi * n - p));
  }
  type.addEventListener('change', refresh); amount.addEventListener('input', refresh); months.addEventListener('input', refresh); refresh();
})();
