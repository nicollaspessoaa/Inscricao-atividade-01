function formatDateExtenso(iso) {
  // espera "YYYY-MM-DD" e devolve "D de <mês> de YYYY"
  if (!iso || typeof iso !== 'string') return '';
  const [y, m, d] = iso.split('-').map(s => s.trim());
  const meses = [
    'janeiro','fevereiro','março','abril','maio','junho',
    'julho','agosto','setembro','outubro','novembro','dezembro'
  ];
  const mi = parseInt(m, 10) - 1;
  const di = parseInt(d, 10);
  if (Number.isNaN(mi) || Number.isNaN(di) || mi < 0 || mi > 11) return iso;
  return `${di} de ${meses[mi]} de ${y}`;
}

async function loadMe() {
  const container = document.getElementById('profile');
  container.textContent = 'Carregando...';

  try {
    const res = await fetch('/api/me', {
      credentials: 'same-origin',   // <— envia o JSESSIONID
      cache: 'no-store'
    });

    const data = await res.json();
    if (!res.ok) throw new Error(data.error || 'Erro');

    const birthLong = formatDateExtenso(data.birthDate);

    container.innerHTML = `
      <div class="profile-field"><strong>Nome:</strong> ${data.firstName} ${data.lastName}</div>
      <div class="profile-field"><strong>Usuário:</strong> ${data.username}</div>
      <div class="profile-field"><strong>Email:</strong> ${data.email}</div>
      <div class="profile-field"><strong>Cargo:</strong> ${data.role}</div>
      <div class="profile-field"><strong>Data Nascimento:</strong> ${birthLong}</div>
      <div class="profile-field"><strong>País/Região:</strong> ${data.country}</div>
    `;
  } catch (err) {
    alert('Você precisa estar logado. Redirecionando...');
    location.href = 'index.html';
  }
}

document.getElementById('logoutBtn').addEventListener('click', async () => {
  await fetch('/api/logout', { method: 'POST', credentials: 'same-origin' });
  location.href = 'index.html';
});

loadMe();
