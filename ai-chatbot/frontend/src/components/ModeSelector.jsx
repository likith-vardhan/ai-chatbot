import React from "react";

/**
 * Lets the user explicitly pick which AI feature to use, or leave it on
 * "Auto" to let the backend's prompt routing service decide.
 */
const MODES = [
  { value: "auto", label: "Auto" },
  { value: "qa", label: "Q&A" },
  { value: "image", label: "Image" },
  { value: "recipe", label: "Recipe" },
];

function ModeSelector({ selectedMode, onSelectMode }) {
  return (
    <div className="mode-selector">
      {MODES.map((mode) => (
        <button
          key={mode.value}
          type="button"
          className={`mode-btn ${selectedMode === mode.value ? "active" : ""}`}
          onClick={() => onSelectMode(mode.value)}
        >
          {mode.label}
        </button>
      ))}
    </div>
  );
}

export default ModeSelector;
