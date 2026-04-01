package com.teodo.linktree.controller;

import com.teodo.linktree.model.Link;
import com.teodo.linktree.model.UserProfile;
import com.teodo.linktree.repository.LinkRepository;
import com.teodo.linktree.repository.ProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class WebController {

    @Autowired
    private ProfileRepository profileRepository;
    @Autowired
    private LinkRepository linkRepository;

    @GetMapping("/user/{username}")
    public UserProfile getUserProfile(@PathVariable String username) {
        return profileRepository.findByUsername(username);
    }

    @PostMapping("/click/{linkId}")
    public void incrementClick(@PathVariable Long linkId) {
        linkRepository.findById(linkId).ifPresent(link -> {
            link.setClicks(link.getClicks() + 1);
            linkRepository.save(link);
        });
    }

    @PostMapping("/user/{username}/theme")
    public void updateTheme(@PathVariable String username, @RequestBody Map<String, String> payload) {
        UserProfile user = profileRepository.findByUsername(username);
        if (user != null && payload.containsKey("theme")) {
            user.setTheme(payload.get("theme"));
            profileRepository.save(user);
        }
    }

    @PostMapping("/user/{username}/add-link")
    public void addLink(@PathVariable String username, @RequestBody Map<String, String> payload) {
        UserProfile user = profileRepository.findByUsername(username);
        if (user != null) {
            Link newLink = new Link();
            newLink.setTitle(payload.get("title"));
            newLink.setUrl(payload.get("url"));
            newLink.setClicks(0);
            newLink.setUserProfile(user);
            linkRepository.save(newLink);
        }
    }

    @DeleteMapping("/link/{id}")
    public void deleteLink(@PathVariable Long id) {
        linkRepository.deleteById(id);
    }

    @GetMapping("/setup")
    public String setup() {
        if(profileRepository.findByUsername("Teodor") != null) return "Datele exista deja!";

        UserProfile user = new UserProfile();
        user.setUsername("Teodor");
        user.setDisplayName("Teodor Filea");
        user.setBio("Salut! Acesta este portofoliul meu de GitHub.");
        user.setTheme("light");

        Link l1 = new Link();
        l1.setTitle("GitHub-ul Meu");
        l1.setUrl("https://github.com/TeodorFilea");
        l1.setUserProfile(user);

        user.setLinks(Arrays.asList(l1));
        profileRepository.save(user);
        return "Setup finalizat!";
    }
}