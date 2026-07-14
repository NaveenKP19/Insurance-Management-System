const API_BASE_URL = "http://localhost:8080/api";

async function apiRequest(url, method = "GET", body = null) {

    const options = {
        method: method,
        headers: {
            "Content-Type": "application/json",
            "X-Auth-Token": getToken()
        }
    };

    if (body) {
        options.body = JSON.stringify(body);
    }

    const response = await fetch(API_BASE_URL + url, options);

    if (!response.ok) {
        throw await response.json();
    }

    if (response.status === 204) {
        return null;
    }

    const contentType = response.headers.get("content-type");

    if (contentType && contentType.includes("application/json")) {
        return await response.json();
    }

    return await response.text();
}