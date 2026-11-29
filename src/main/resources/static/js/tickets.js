document.addEventListener("DOMContentLoaded", () => {
  const ticketForm = document.getElementById("ticketForm");
  const ticketMessage = document.getElementById("ticketMessage");
  const categorySelect = document.getElementById("ticketCategory");
  // Replace these values with the exact constants in your Catergory enum.
  ["TECHNICAL", "BILLING", "GENERAL"].forEach(value => {
    const option = document.createElement("option"); option.value = value; option.textContent = value; categorySelect.appendChild(option);
  });
  loadAgents(); loadTickets();
  async function loadAgents() {
    const select = document.getElementById("agentSelect");
    try {
      const agents = await api.get("/api/users/role/AGENT");
      select.innerHTML = '<option value="">Select an agent</option>';
      agents.forEach(agent => {
        const option = document.createElement("option");
        option.value = agent.userID || agent.userId || agent.id;
        option.textContent = `${agent.firstName || ""} ${agent.lastName || ""} (${agent.email || ""})`.trim();
        select.appendChild(option);
      });
    } catch (error) { select.innerHTML = '<option value="">Could not load agents</option>'; showMessage(ticketMessage, error.message, "error"); }
  }
  ticketForm.addEventListener("submit", async event => {
    event.preventDefault();
    const payload = Object.fromEntries(new FormData(ticketForm).entries());
    delete payload.ticketReference;
    try {
      const result = await api.post("/api/tickets", payload);
      showMessage(ticketMessage, `Ticket created. Reference: ${result.ticketReference ?? "created"}`, "success");
      ticketForm.reset(); loadTickets();
    } catch (error) { showMessage(ticketMessage, error.message, "error"); }
  });
  document.getElementById("ticketLookup").addEventListener("submit", async event => {
    event.preventDefault(); const ref = new FormData(event.currentTarget).get("reference");
    try { renderTicket(await api.get(`/api/tickets/reference/${encodeURIComponent(ref)}`)); }
    catch (error) { document.getElementById("lookupResult").textContent = error.message; }
  });
  document.getElementById("ticketIdLookup").addEventListener("submit", async event => {
    event.preventDefault(); const id = new FormData(event.currentTarget).get("ticketId");
    try { renderTicket(await api.get(`/api/tickets/${encodeURIComponent(id)}`)); }
    catch (error) { document.getElementById("lookupResult").textContent = error.message; }
  });
  function renderTicket(t) {
    document.getElementById("lookupResult").innerHTML = `<b>Ticket #${escapeHtml(t.ticketReference)}</b><p>${escapeHtml(t.ticketTitle)}</p><p>${escapeHtml(t.ticketDescription)}</p><span class="badge">${escapeHtml(t.ticketStatus)}</span> <span class="badge">${escapeHtml(t.ticketPriority)}</span><p class="small">Assigned to: ${escapeHtml(t.user?.email || "Not available")}</p>`;
  }
  document.getElementById("refreshTickets").addEventListener("click", loadTickets);
  async function loadTickets() {
    const rows = document.getElementById("ticketRows");
    try {
      const tickets = await api.get("/api/tickets");
      rows.innerHTML = tickets.length ? tickets.map(t => `<tr><td>${escapeHtml(t.ticketReference)}</td><td>${escapeHtml(t.ticketTitle)}</td><td><span class="badge">${escapeHtml(t.ticketStatus)}</span></td><td>${escapeHtml(t.ticketPriority)}</td><td>${escapeHtml(t.user?.email || "—")}</td></tr>`).join("") : '<tr><td colspan="5">No tickets found.</td></tr>';
    } catch (error) { rows.innerHTML = `<tr><td colspan="5">${escapeHtml(error.message)} — implement GET /api/tickets.</td></tr>`; }
  }
});
