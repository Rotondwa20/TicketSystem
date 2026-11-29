
window.api = {
    async request(path, options = {}) {

        const response = await fetch(
            `${window.APP_CONFIG.API_BASE_URL}${path}`,
            {
                ...options,
                headers: {
                    "Content-Type": "application/json",
                    ...(options.headers || {})
                }
            }
        );

        const text = await response.text();

        let data = null;

        try {
            data = text ? JSON.parse(text) : null;
        } catch {
            data = text;
        }

        if (!response.ok) {
            const message =
                (data && (data.message || data.error)) ||
                `Request failed (${response.status})`;

            throw new Error(message);
        }

        return data;
    },

    get(path) {
        return this.request(path);
    },

    post(path, body) {
        return this.request(path, {
            method: "POST",
            body: JSON.stringify(body)
        });
    },

    put(path, body) {
        return this.request(path, {
            method: "PUT",
            body: JSON.stringify(body)
        });
    }
};