const form = document.getElementById('loginForm');
const msg = document.getElementById('loginMsg');

form.addEventListener('submit', async (e) => {
  e.preventDefault();
  msg.textContent = 'Entrando...';
  msg.className = '';

  const params = new URLSearchParams(new FormData(form));

  try {
    const res = await fetch('/api/login', {
      method: 'POST',
      headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
      body: params.toString(),
      credentials: 'same-origin'     // <— garante envio/recebimento do cookie
    });

    const ct = res.headers.get('content-type') || '';
    const data = ct.includes('application/json') ? await res.json() : {};
    if (!res.ok) throw new Error(data.error || 'Falha no login');

    msg.textContent = 'Login realizado com sucesso!';
    msg.className = 'success';
    // use replace para não deixar voltar com Back
    location.replace('profile.html');
  } catch (err) {
    msg.textContent = err.message;
    msg.className = 'error';
  }
});
