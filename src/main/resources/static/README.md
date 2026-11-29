# TicketDesk frontend

A plain HTML, CSS and JavaScript frontend for the Spring Boot TicketSystem project.

## Pages
- `index.html` – welcome page
- `login.html` – login form
- `signup.html` – user registration
- `dashboard.html` – overview
- `tickets.html` – create and search tickets
- `customers.html` – create and list customers
- `users.html` – list users and filter by role

## Run
1. Start your Spring Boot application on `http://localhost:8080`.
2. Open this folder in VS Code or IntelliJ.
3. Run `index.html` with a local static server (recommended: VS Code Live Server). Avoid opening pages as `file://` if browser CORS restrictions occur.
4. Configure the backend URL in `js/config.js`.

## Backend endpoints expected
- `POST /api/users`
- `GET /api/users`
- `GET /api/users/role/{role}`
- `POST /api/customers`
- `GET /api/customers`
- `GET /api/customers/email/{email}`
- `POST /api/tickets`
- `GET /api/tickets`
- `GET /api/tickets/{ticketId}`
- `GET /api/tickets/reference/{ticketReference}`

## Important backend gaps / assumptions
- Your shared backend code has user creation but no authentication/login endpoint. The login form is wired to `POST /api/auth/login` as a placeholder. Implement Spring Security authentication before using it. Do not treat client-side localStorage as secure authentication.
- Add `GET /api/tickets` to your TicketController and a `getAllTickets()` method in TicketService for the ticket table and dashboard count.
- Ticket category options in `js/tickets.js` are example enum values (`TECHNICAL`, `BILLING`, `GENERAL`). Replace them with the exact constants from your `Catergory` enum.
- `GET /api/customers/email/{email}` currently returns only a String email based on the CustomerService method you shared. For a full customer detail lookup, change that service/controller endpoint to return `CustomerResponse`.
- The create ticket form expects customer UUID. A customer search/list endpoint returning customer IDs would improve this workflow.
- Signup exposes CUSTOMER and AGENT roles only in the UI. Enforce role assignment and authorization on the server; never trust the role supplied by the browser.
- If the backend uses Spring Security, configure CORS for the frontend origin and secure the relevant endpoints.

## Security
This frontend is a starter interface, not a complete authentication system. Add server-side authentication, authorization, validation, and role-based access control before production use.
