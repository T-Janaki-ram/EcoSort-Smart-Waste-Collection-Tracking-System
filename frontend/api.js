const API_BASE_URL = "http://localhost:8080/api";

async function registerUser(userData) {
    try {
        const response = await fetch(`${API_BASE_URL}/auth/register`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(userData)
        });
        if (!response.ok) {
            const errorText = await response.text();
            throw new Error(errorText || "Registration failed");
        }
        return await response.json();
    } catch (error) {
        console.error("API Error:", error);
        throw error;
    }
}

// New: Submit a waste collection request
async function createWasteRequest(userId, requestData) {
    try {
        const response = await fetch(`${API_BASE_URL}/requests/create/${userId}`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(requestData)
        });
        if (!response.ok) {
            throw new Error("Failed to submit waste collection request");
        }
        return await response.json();
    } catch (error) {
        console.error("API Error:", error);
        throw error;
    }
}
// New: Fetch all collection requests for Admin view
async function getAllRequests() {
    try {
        const response = await fetch(`${API_BASE_URL}/requests/all`, {
            method: "GET",
            headers: { "Content-Type": "application/json" }
        });
        if (!response.ok) {
            throw new Error("Failed to fetch requests");
        }
        return await response.json();
    } catch (error) {
        console.error("API Error:", error);
        throw error;
    }
}
// Submit a waste collection request (updated to support photo/comments)
async function createWasteRequest(userId, requestData) {
    try {
        const response = await fetch(`${API_BASE_URL}/requests/create/${userId}`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(requestData)
        });
        if (!response.ok) {
            throw new Error("Failed to submit waste collection request");
        }
        return await response.json();
    } catch (error) {
        console.error("API Error:", error);
        throw error;
    }
}
// Update waste collection request status (Admin action)
async function updateRequestStatus(requestId, newStatus) {
    try {
        const response = await fetch(`${API_BASE_URL}/requests/update-status/${requestId}?status=${newStatus}`, {
            method: "PUT",
            headers: { "Content-Type": "application/json" }
        });
        if (!response.ok) {
            throw new Error("Failed to update request status");
        }
        return await response.json();
    } catch (error) {
        console.error("API Error:", error);
        throw error;
    }
}
// Update waste collection request status (Admin action)
async function updateRequestStatus(requestId, newStatus) {
    try {
        const response = await fetch(`${API_BASE_URL}/requests/update-status/${requestId}?status=${newStatus}`, {
            method: "PUT",
            headers: { "Content-Type": "application/json" }
        });
        if (!response.ok) {
            throw new Error("Failed to update request status");
        }
        return await response.json();
    } catch (error) {
        console.error("API Error:", error);
        throw error;
    }
}