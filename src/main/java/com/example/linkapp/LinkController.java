package com.example.linkapp;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;

@RestController
@CrossOrigin
public class LinkController {

    private LinkManager manager = new LinkManager();

    @GetMapping("/links")
    public ArrayList<Link> getLinks() {
        return manager.getLinks();
    }

    @PostMapping("/add")
    public String addLink(@RequestParam String url) {
        return manager.addLink(url);
    }

    @PostMapping("/visit/{index}")
    public void visit(@PathVariable int index) {
        manager.visitLink(index);
    }

    @DeleteMapping("/delete/{index}")
    public void delete(@PathVariable int index) {
        manager.deleteLink(index);
    }
}