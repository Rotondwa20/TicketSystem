document.addEventListener("DOMContentLoaded", async () => {
  const message = document.getElementById("pageMessage");
  const loadCount = async (path, id) => {
    try { const data = await api.get(path); document.getElementById(id).textContent = Array.isArray(data) ? data.length : "—"; }
    catch { document.getElementById(id).textContent = "—"; }
  };
  await Promise.all([
    loadCount("/api/tickets", "ticketCount"),
    loadCount("/api/customers", "customerCount"),
    loadCount("/api/users", "userCount")
  ]);
  showMessage(message, "If the ticket count is blank, add GET /api/tickets to your backend service and controller.");
});
