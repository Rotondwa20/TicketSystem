document.addEventListener("DOMContentLoaded", () => {
    const signup = document.getElementById("signupForm");
    if (signup) signup.addEventListener("submit", async event => {
        event.preventDefault();
        const form = new FormData(signup);
        const message = document.getElementById("formMessage");
        const payload = Object.fromEntries(form.entries());
        try {
            await api.post("/api/users", payload);
            showMessage(message, "Account created. You can now log in once authentication is configured.", "success");
            signup.reset();
        } catch (error) {
            showMessage(message, error.message, "error");
        }
    });

    const login = document.getElementById("loginForm");
    if (login) login.addEventListener("submit", async event => {
        event.preventDefault();
        const payload = Object.fromEntries(new FormData(login).entries());
        const message = document.getElementById("formMessage");
        try {
            const result = await api.post(window.APP_CONFIG.LOGIN_ENDPOINT, payload);
            // Expected response: { token, user } or a user object. Adjust to your auth implementation.
            if (result && result.token) localStorage.setItem("ticketdeskToken", result.token);
            if (result && result.user) localStorage.setItem("ticketdeskUser", JSON.stringify(result.user));
            else localStorage.setItem("ticketdeskUser", JSON.stringify(result || {email: payload.email}));
            window.location.href = "dashboard.html";
        } catch (error) {
            showMessage(message, `${error.message}. Your shared Spring Boot code does not yet include a login endpoint; implement authentication at ${window.APP_CONFIG.LOGIN_ENDPOINT}.`, "error");
        }
    });
});
