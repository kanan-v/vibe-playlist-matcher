package com.example.vibe_playlist_matcher.service;

import com.example.vibe_playlist_matcher.records.SongResponse;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;


@Service
@RequiredArgsConstructor
public class SongLoader {
//    private final VectorStore vectorStore;
private final VectorStore vectorStore;

    @PostConstruct
    public void loadSongs() {

        List<Document> songs = List.of(

                new Document(
                        """
                        When you feel broken and lost,
                        lights will guide you home
                        and ignite your bones.
                        """,
                        Map.of(
                                "song", "Fix You",
                                "genre", "Rock"
                        )
                ),

                new Document(
                        """
                        A lonely person struggling with emotional pain,
                        darkness and hopelessness.
                        """,
                        Map.of(
                                "song", "Numb",
                                "genre", "Rock"
                        )
                ),

                new Document(
                        """
                        A song about happiness,
                        dancing and enjoying life.
                        """,
                        Map.of(
                                "song", "Happy",
                                "genre", "Pop"
                        )
                ),

                new Document(
                        """
                        A motivational song about becoming stronger
                        after difficult situations.
                        """,
                        Map.of(
                                "song", "Stronger",
                                "genre", "Pop"
                        )
                )

        );

        vectorStore.delete(List.of());
        vectorStore.add(songs);

        System.out.println("Songs loaded into PGVector!");
    }

    public List<SongResponse> search(String feeling) {

        SearchRequest request = SearchRequest.builder()
                .query(feeling)
                .topK(3)
                .filterExpression("genre == 'Rock'")
                .build();

        List<Document> documents = vectorStore.similaritySearch(request);
        return documents.stream()
                .map(doc -> new SongResponse(
                        doc.getMetadata().get("song").toString(),
                        doc.getMetadata().get("genre").toString(),
                        doc.getScore()
                ))
                .toList();

    }

}
