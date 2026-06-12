import React, { useEffect, useRef, useState } from "react";
import ChatMessage from "./ChatMessage";
import ModeSelector from "./ModeSelector";
import { sendChatMessage } from "../api/chatApi";

/**
 * Main chat interface component.
 * Manages message history, user input, mode selection, and communication
 * with the backend's unified /api/chat endpoint.
 */
function ChatWindow() {
  const [messages, setMessages] = useState([
    {
      sender: "bot",
      type: "qa",
      content:
        "Hi! I'm your AI assistant. Ask me anything, request an image " +
        '(e.g. "generate an image of a sunset over mountains"), or ask for ' +
        'a recipe (e.g. "suggest a recipe with chicken and spinach").',
    },
  ]);
  const [input, setInput] = useState("");
  const [mode, setMode] = useState("auto");
  const [loading, setLoading] = useState(false);

  const messagesEndRef = useRef(null);

  // Auto-scroll to the latest message
  useEffect(() => {
    messagesEndRef.current?.scrollIntoView({ behavior: "smooth" });
  }, [messages, loading]);

  const handleSend = async () => {
    const trimmed = input.trim();
    if (!trimmed || loading) return;

    const userMessage = { sender: "user", content: trimmed };
    setMessages((prev) => [...prev, userMessage]);
    setInput("");
    setLoading(true);

    try {
      const response = await sendChatMessage(trimmed, mode);
      setMessages((prev) => [
        ...prev,
        {
          sender: "bot",
          type: response.type,
          content: response.content,
          imageUrl: response.imageUrl,
        },
      ]);
    } catch (error) {
      const errorMessage =
        error?.response?.data?.content ||
        "Something went wrong while contacting the AI service. Please try again.";
      setMessages((prev) => [
        ...prev,
        { sender: "bot", type: "error", content: errorMessage },
      ]);
    } finally {
      setLoading(false);
    }
  };

  const handleKeyDown = (e) => {
    if (e.key === "Enter" && !e.shiftKey) {
      e.preventDefault();
      handleSend();
    }
  };

  return (
    <div className="chat-window">
      <div className="messages-list">
        {messages.map((msg, idx) => (
          <ChatMessage key={idx} message={msg} />
        ))}
        {loading && <div className="loading-indicator">AI is thinking...</div>}
        <div ref={messagesEndRef} />
      </div>

      <ModeSelector selectedMode={mode} onSelectMode={setMode} />

      <div className="input-area">
        <input
          type="text"
          placeholder="Type your message..."
          value={input}
          onChange={(e) => setInput(e.target.value)}
          onKeyDown={handleKeyDown}
          disabled={loading}
        />
        <button onClick={handleSend} disabled={loading || !input.trim()}>
          Send
        </button>
      </div>
    </div>
  );
}

export default ChatWindow;
