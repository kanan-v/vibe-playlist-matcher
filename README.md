# AI Vibe Playlist Matcher 🎵

AI-powered semantic playlist matcher built using Spring AI, Ollama embeddings, PostgreSQL, and PGVector.

This project demonstrates how vector embeddings and semantic similarity search can be used to recommend songs based on the emotional meaning of user input instead of traditional keyword matching.

---

# 🚀 Features

- Semantic song matching using AI embeddings
- Emotion/vibe-based search
- Vector similarity search with PGVector
- Metadata filtering by genre
- Local embeddings using Ollama
- REST API built with Spring Boot
- PostgreSQL vector database integration

---

# 🧠 How It Works

Traditional search relies on keywords:

```sql
WHERE lyrics LIKE '%sad%'
```

This project uses semantic vector search instead.

Example:

Input:

```text
I am feeling sad and want to give up
```

Can successfully match songs like:

- Fix You
- Numb

Even if the word `"sad"` does not exist in the lyrics.

The application converts:
- song lyrics/descriptions
- user feelings

into vector embeddings using Ollama.

These vectors are stored in PostgreSQL using PGVector and compared using similarity search.

---

# 🛠️ Tech Stack

- Java 21
- Spring Boot
- Spring AI
- Ollama
- PostgreSQL
- PGVector
- Maven
- Docker

---

# 📂 Project Structure

```text
src/main/java/com/example/vibe_playlist_matcher
│
├── controller
│   └── VibeController.java
│
├── service
│   ├── SongLoader.java
│   └── VibeSearchService.java
│
├── dto
│   └── SongResponse.java
│
└── VibePlaylistMatcherApplication.java
```

---

# ⚙️ Setup Instructions

## 1️⃣ Clone Repository

```bash
git clone https://github.com/kanan-v/vibe-playlist-matcher.git
cd vibe-playlist-matcher
```

---

## 2️⃣ Start PostgreSQL + PGVector

Run Docker container:

```bash
docker run --name vibe-db \
-e POSTGRES_USER=my-user \
-e POSTGRES_PASSWORD=password \
-e POSTGRES_DB=vibe_db \
-p 5435:5432 \
-d pgvector/pgvector:0.8.1-pg18-trixie
```

---

## 3️⃣ Start Ollama

Install Ollama:

https://ollama.com/

Start Ollama server:

```bash
ollama serve
```

Pull embedding model:

```bash
ollama pull nomic-embed-text
```

---

## 4️⃣ Configure Application

Update `application.yaml`:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5435/vibe_db
    username: my-user
    password: password

  ai:
    ollama:
      base-url: http://localhost:11434

      embedding:
        model: nomic-embed-text

    vectorstore:
      pgvector:
        initialize-schema: true
```

---

## 5️⃣ Run Application

```bash
./mvnw spring-boot:run
```

---

# 🎯 Example API

## Request

```http
GET /match-vibe?feeling=I am feeling sad and want to give up
```

---

## Example Response

```json
[
  {
    "song": "Numb",
    "genre": "Rock",
    "score": 0.67
  },
  {
    "song": "Fix You",
    "genre": "Rock",
    "score": 0.58
  }
]
```

---

# 🔍 Example Semantic Search Behavior

| User Feeling | Possible Match |
|---|---|
| "I feel broken and hopeless" | Fix You |
| "I feel emotionally numb" | Numb |
| "I want to dance and celebrate" | Happy |

---

# 📊 Concepts Demonstrated

- Embeddings
- Semantic Search
- Vector Databases
- Similarity Search
- Metadata Filtering
- AI-powered Retrieval
- Spring AI Integration
- Retrieval-Augmented Generation (RAG) foundations

---

# 🧪 Future Improvements

- Add OpenAI embeddings support
- Add frontend UI
- Add playlist generation
- Add multilingual support
- Add user personalization
- Add hybrid keyword + vector search

---

# 👨‍💻 Author

Kanan V

---
