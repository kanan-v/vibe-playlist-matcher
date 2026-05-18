package com.example.vibe_playlist_matcher;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.TimeZone;

@SpringBootApplication
public class VibePlaylistMatcherApplication {



	public static void main(String[] args) {

        TimeZone.setDefault(TimeZone.getTimeZone("Asia/Kolkata"));

        System.out.println("JVM TZ = " + TimeZone.getDefault());

        SpringApplication.run(VibePlaylistMatcherApplication.class, args);
	}

}
