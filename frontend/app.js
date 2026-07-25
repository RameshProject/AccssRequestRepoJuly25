const form = document.getElementById('request-form');
const messageEl = document.getElementById('message');
const errorEl = document.getElementById('error');
const listEl = document.getElementById('requests-list');

async function loadRequests() {
  listEl.innerHTML = '';
  try {
    const response = await fetch('http://localhost:8080/api/requests');
    if (!response.ok) {
      throw new Error('Unable to load requests');
    }
    const requests = await response.json();
    if (!requests.length) {
      listEl.innerHTML = '<li>No requests yet.</li>';
      return;
    }
    requests.forEach((request) => {
      const li = document.createElement('li');
      li.innerHTML = `<strong>${request.account}</strong> - ${request.entitlement} (${request.status})<br>${request.justification}`;
      listEl.appendChild(li);
    });
  } catch (error) {
    listEl.innerHTML = '<li>Failed to load requests.</li>';
  }
}

form.addEventListener('submit', async (event) => {
  event.preventDefault();
  messageEl.textContent = '';
  errorEl.textContent = '';

  const payload = {
    account: document.getElementById('account').value.trim(),
    entitlement: document.getElementById('entitlement').value.trim(),
    justification: document.getElementById('justification').value.trim(),
  };

  try {
    const response = await fetch('http://localhost:8080/api/request', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(payload),
    });

    if (!response.ok) {
      const errorData = await response.json().catch(() => ({}));
      throw new Error(errorData.account || errorData.entitlement || errorData.justification || 'Unable to submit request');
    }

    form.reset();
    messageEl.textContent = 'Request created successfully.';
    await loadRequests();
  } catch (error) {
    errorEl.textContent = error.message;
  }
});

loadRequests();
