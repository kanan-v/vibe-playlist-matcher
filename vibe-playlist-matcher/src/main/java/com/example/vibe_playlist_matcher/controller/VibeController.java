package com.example.vibe_playlist_matcher.controller;

import com.example.vibe_playlist_matcher.records.SongResponse;
import com.example.vibe_playlist_matcher.service.SongLoader;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class VibeController {

    private final SongLoader songLoader;

    @GetMapping("/match-vibe")
    public List<SongResponse> matchVibe(@RequestParam String feeling){
        return songLoader.search(feeling);
    }

}
