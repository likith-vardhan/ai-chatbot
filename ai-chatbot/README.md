# AI-Powered ChatBot

A full-stack AI chatbot application featuring:
- **Q&A Chatbot** — general question answering
- **Image Generation** — text-to-image via OpenAI (DALL-E)
- **Recipe Recommendation** — suggests recipes based on ingredients/preferences
- **Dynamic Prompt Routing** — automatically detects which feature to invoke based on the user's message

**Backend:** Java 17, Spring Boot 3, Spring AI, OpenAI API
**Frontend:** ReactJS

---

## Project Structure

```
ai-chatbot/
├── backend/
│   ├── pom.xml
│   ├── .env.example
│   └── src/main/
│       ├── java/com/example/aichatbot/
│       │   ├── AiChatbotApplication.java
│       │   ├── config/
│       │   │   ├── AiConfig.java
│       │   │   ├── WebConfig.java
│       │   │   └── GlobalExceptionHandler.java
│       │   ├── controller/
│       │   │   ├── ChatController.java
│       │   │   ├── ImageController.java
│       │   │   └── RecipeController.java
│       │   ├── service/
│       │   │   ├── QaService.java
│       │   │   ├── ImageGenerationService.java
│       │   │   ├── RecipeService.java
│       │   │   └── PromptRoutingService.java
│       │   └── dto/
│       │       ├── ChatRequest.java
│       │       ├── ChatResponse.java
│       │       ├── ImageRequest.java
│       │       └── RecipeRequest.java
│       └── resources/
│           └── application.yml
└── frontend/
    ├── package.json
    ├── .env.example
    ├── public/index.html
    └── src/
        ├── index.js
        ├── index.css
        ├── App.jsx
        ├── api/chatApi.js
        └── components/
            ├── ChatWindow.jsx
            ├── ChatMessage.jsx
            └── ModeSelector.jsx
```

---

## Prerequisites

- Java 17+
- Maven 3.8+
- Node.js 18+ and npm
- An OpenAI API key with access to chat models (e.g. `gpt-4o-mini`) and image models (e.g. `dall-e-3`)

---

## 1. Backend Setup (Spring Boot)

### Step 1 — Configure environment variables

Copy the example env file and fill in your OpenAI API key:

```bash
cd backend
cp .env.example .env
```

Edit `.env`:

```
OPENAI_API_KEY=sk-your-real-key-here
OPENAI_CHAT_MODEL=gpt-4o-mini
OPENAI_IMAGE_MODEL=dall-e-3
SERVER_PORT=8080
ALLOWED_ORIGINS=http://localhost:3000
```

> **Note:** Spring Boot does not load `.env` files automatically. The simplest
> options are:
>
> 1. Export the variables in your shell before running the app:
>    ```bash
>    export $(grep -v '^#' .env | xargs)
>    ```
> 2. Or set them directly as environment variables / IDE run configuration.
> 3. Or add the `me.paulschwarz:spring-dotenv` dependency to `pom.xml` if you
>    prefer automatic `.env` loading.

### Step 2 — Build the project

```bash
cd backend
mvn clean install
```

### Step 3 — Run the application

```bash
mvn spring-boot:run
```

The backend will start on **http://localhost:8080**.

---

## 2. Frontend Setup (ReactJS)

### Step 1 — Install dependencies

```bash
cd frontend
npm install
```

### Step 2 — Configure environment variables

```bash
cp .env.example .env
```

Edit `.env` if your backend runs on a different host/port:

```
REACT_APP_API_BASE_URL=http://localhost:8080/api
```

### Step 3 — Run the frontend

```bash
npm start
```

The app will open at **http://localhost:3000**.

---

## 3. API Reference

### Unified Chat Endpoint (Dynamic Prompt Routing)

`POST /api/chat`

Request body:
```json
{
  "message": "What is the capital of France?",
  "mode": "auto"
}
```

- `mode` can be `"auto"`, `"qa"`, `"image"`, or `"recipe"`.
- In `"auto"` mode, the backend inspects the message text:
  - Phrases like "generate an image of...", "draw...", "picture of..." → routed to **image generation**
  - Phrases like "recipe", "what can I cook with...", "dinner idea" → routed to **recipe recommendation**
  - Everything else → routed to **Q&A**

Response body:
```json
{
  "type": "qa",
  "content": "The capital of France is Paris.",
  "imageUrl": null
}
```

#### curl examples

**Q&A:**
```bash
curl -X POST http://localhost:8080/api/chat \
  -H "Content-Type: application/json" \
  -d '{"message": "What is the capital of France?", "mode": "auto"}'
```

**Image generation (auto-detected):**
```bash
curl -X POST http://localhost:8080/api/chat \
  -H "Content-Type: application/json" \
  -d '{"message": "Generate an image of a futuristic city at sunset", "mode": "auto"}'
```

**Recipe recommendation (auto-detected):**
```bash
curl -X POST http://localhost:8080/api/chat \
  -H "Content-Type: application/json" \
  -d '{"message": "Suggest a recipe using chicken, spinach, and garlic", "mode": "auto"}'
```

---

### Dedicated Image Generation Endpoint

`POST /api/image`

```bash
curl -X POST http://localhost:8080/api/image \
  -H "Content-Type: application/json" \
  -d '{"prompt": "A serene mountain lake at dawn, photorealistic"}'
```

Response:
```json
{
  "type": "image",
  "content": "Image generated successfully.",
  "imageUrl": "https://oaidalleapiprodscus.blob.core.windows.net/..."
}
```

---

### Dedicated Recipe Recommendation Endpoint

`POST /api/recipe`

```bash
curl -X POST http://localhost:8080/api/recipe \
  -H "Content-Type: application/json" \
  -d '{"ingredients": "tofu, broccoli, soy sauce, rice"}'
```

Response:
```json
{
  "type": "recipe",
  "content": "1. Recipe Name: Tofu and Broccoli Stir-Fry\n2. Ingredients:...\n3. Instructions:...\n4. Estimated Cooking Time: 25 minutes",
  "imageUrl": null
}
```

---

## 4. Postman Collection (Manual Setup)

Create a Postman collection with the following requests:

| Name | Method | URL | Body (raw JSON) |
|---|---|---|---|
| Chat (Auto) | POST | `http://localhost:8080/api/chat` | `{"message": "Tell me a fun fact", "mode": "auto"}` |
| Generate Image | POST | `http://localhost:8080/api/image` | `{"prompt": "A cat astronaut floating in space"}` |
| Recommend Recipe | POST | `http://localhost:8080/api/recipe` | `{"ingredients": "eggs, cheese, bread"}` |

Set header `Content-Type: application/json` on each request.

---

## 5. Deployment

### Backend
1. Build a production JAR:
   ```bash
   cd backend
   mvn clean package -DskipTests
   ```
2. Run it with environment variables set:
   ```bash
   OPENAI_API_KEY=sk-... java -jar target/ai-chatbot-1.0.0.jar
   ```
3. For containerized deployment, create a `Dockerfile`:
   ```dockerfile
   FROM eclipse-temurin:17-jre
   WORKDIR /app
   COPY target/ai-chatbot-1.0.0.jar app.jar
   ENTRYPOINT ["java", "-jar", "app.jar"]
   ```
   Build & run:
   ```bash
   docker build -t ai-chatbot-backend .
   docker run -p 8080:8080 -e OPENAI_API_KEY=sk-... ai-chatbot-backend
   ```

### Frontend
1. Build static assets:
   ```bash
   cd frontend
   npm run build
   ```
2. Serve the `build/` folder with any static host (Nginx, Vercel, Netlify, S3 + CloudFront).
3. Ensure `REACT_APP_API_BASE_URL` points to your deployed backend URL at build time.

---

## 6. Troubleshooting

- **401/403 errors from OpenAI**: verify `OPENAI_API_KEY` is set correctly and has not expired.
- **CORS errors in browser**: ensure `ALLOWED_ORIGINS` in backend `.env` includes your frontend's URL.
- **Image generation fails**: confirm your OpenAI account has access to the configured image model (`dall-e-3` by default).
- **Slow responses**: AI model calls (especially image generation) can take several seconds; this is normal.
