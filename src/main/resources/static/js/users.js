document.addEventListener("DOMContentLoaded", () => {
  const role = document.getElementById("roleFilter");
  document.getElementById("refreshUsers").addEventListener("click", loadUsers);
  role.addEventListener("change", loadUsers);
  loadUsers();
  async function loadUsers() {
    const rows = document.getElementById("userRows"), selected = role.value;
    try {
      const users = await api.get(selected ? `/api/users/role/${selected}` : "/api/users");
      rows.innerHTML = users.length ? users.map(u => `<tr><td>${escapeHtml(`${u.firstName || ""} ${u.lastName || ""}`.trim())}</td><td>${escapeHtml(u.email)}</td><td>${escapeHtml(u.phoneNumber)}</td><td><span class="badge">${escapeHtml(u.userRoles)}</span></td></tr>`).join("") : '<tr><td colspan="4">No users found.</td></tr>';
      showMessage(document.getElementById("usersMessage"), `${users.length} user(s) found.`);
    } catch (error) { rows.innerHTML = `<tr><td colspan="4">${escapeHtml(error.message)}</td></tr>`; }
  }
});
