import axios from "axios";

// Base URL for the Spring Boot backend, configurable via .env (REACT_APP_API_BASE_URL)
const API_BASE_URL = process.env.REACT_APP_API_BASE_URL || "http://localhost:8080/api";

const apiClient = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    "Content-Type": "application/json",
  },
});

/**
 * Sends a message to the unified /chat endpoint, which performs dynamic
 * prompt routing on the backend (Q&A, image generation, or recipe).
 *
 * @param {string} message - the user's chat message
 * @param {string} mode - "auto" | "qa" | "image" | "recipe"
 * @returns {Promise<{type: string, content: string, imageUrl: string|null}>}
 */
export const sendChatMessage = async (message, mode = "auto") => {
  const response = await apiClient.post("/chat", { message, mode });
  return response.data;
};

export default apiClient;
