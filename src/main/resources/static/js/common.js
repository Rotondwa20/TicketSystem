document.addEventListener("DOMContentLoaded", () => {
  document.querySelectorAll("[data-logout]").forEach(button => button.addEventListener("click", () => {
    localStorage.removeItem("ticketdeskUser");
    localStorage.removeItem("ticketdeskToken");
    window.location.href = "login.html";
  }));
  const saved = localStorage.getItem("ticketdeskUser");
  const user = saved ? JSON.parse(saved) : null;
  const chip = document.getElementById("currentUser");
  if (chip && user) chip.textContent = user.firstName ? `${user.firstName} ${user.lastName || ""}`.trim() : user.email;
});
function showMessage(element, message, type = "") {
  if (!element) return;
  element.textContent = message;
  element.className = `message ${type}`.trim();
}
function escapeHtml(value) {
  return String(value ?? "").replace(/[&<>"']/g, ch => ({ "&":"&amp;", "<":"&lt;", ">":"&gt;", '"':"&quot;", "'":"&#39;" }[ch]));
}
