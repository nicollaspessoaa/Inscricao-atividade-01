const form = document.getElementById('registerForm');
const msg = document.getElementById('registerMsg');

form.addEventListener('submit', async (e) => {
  e.preventDefault();
  msg.textContent = 'Enviando...';
  msg.className = '';

  const params = new URLSearchParams(new FormData(form));
  try {
    const res = await fetch('/api/register', {
      method: 'POST',
      headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
      body: params.toString()
    });
    const data = await res.json();
    if (!res.ok) throw new Error(data.error || 'Erro ao cadastrar');
    msg.textContent = 'Conta criada! Agora faça login.';
    msg.className = 'success';
    setTimeout(() => location.href = 'index.html', 1200);
  } catch (err) {
    msg.textContent = err.message;
    msg.className = 'error';
  }
});