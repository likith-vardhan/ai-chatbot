import React from "react";

/**
 * Renders a single chat message. Handles three visual types:
 *  - user: message sent by the user
 *  - bot: text response from the AI (qa or recipe)
 *  - error: error message
 * Also renders an image when the message type is "image".
 */
function ChatMessage({ message }) {
  const { sender, type, content, imageUrl } = message;

  const bubbleClass =
    sender === "user" ? "message user" : type === "error" ? "message error" : "message bot";

  return (
    <div className={bubbleClass}>
      {sender !== "user" && type && type !== "error" && (
        <div className="message-tag">{type}</div>
      )}
      <div>{content}</div>
      {imageUrl && (
        <img src={imageUrl} alt="AI generated" className="generated-image" />
      )}
    </div>
  );
}

export default ChatMessage;
