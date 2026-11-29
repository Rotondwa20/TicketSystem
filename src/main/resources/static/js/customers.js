document.addEventListener("DOMContentLoaded", () => {
  const form = document.getElementById("customerForm"), message = document.getElementById("customerMessage");
  form.addEventListener("submit", async event => {
    event.preventDefault(); const payload = Object.fromEntries(new FormData(form).entries());
    try { await api.post("/api/customers", payload); showMessage(message, "Customer created successfully.", "success"); form.reset(); loadCustomers(); }
    catch (error) { showMessage(message, error.message, "error"); }
  });
  document.getElementById("customerLookup").addEventListener("submit", async event => {
    event.preventDefault(); const email = new FormData(event.currentTarget).get("email");
    const result = document.getElementById("customerLookupResult");
    try { const found = await api.get(`/api/customers/email/${encodeURIComponent(email)}`); result.textContent = `Customer email: ${found}`; }
    catch (error) { result.textContent = error.message; }
  });
  document.getElementById("refreshCustomers").addEventListener("click", loadCustomers);
  loadCustomers();
  async function loadCustomers() {
    const rows = document.getElementById("customerRows");
    try {
      const customers = await api.get("/api/customers");
      rows.innerHTML = customers.length ? customers.map(c => `<tr><td>${escapeHtml(c.name)}</td><td>${escapeHtml(c.email)}</td><td>${escapeHtml(c.phoneNumber)}</td></tr>`).join("") : '<tr><td colspan="3">No customers found.</td></tr>';
    } catch (error) { rows.innerHTML = `<tr><td colspan="3">${escapeHtml(error.message)}</td></tr>`; }
  }
});
