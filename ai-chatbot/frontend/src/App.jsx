import React from "react";
import ChatWindow from "./components/ChatWindow";

function App() {
  return (
    <div className="app-container">
      <header className="app-header">
        <h1>AI-Powered ChatBot</h1>
        <p>Q&A &bull; Image Generation &bull; Recipe Recommendations</p>
      </header>
      <ChatWindow />
    </div>
  );
}

export default App;
