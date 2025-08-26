package com.example.SpringBootMd290.controller;

import com.example.SpringBootMd290.dto.DetailItem;
import com.example.SpringBootMd290.dto.RevisionListItem;
import com.example.SpringBootMd290.repository.Md290Repository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class Md290ApiController {

    private final Md290Repository repo;

    public Md290ApiController(Md290Repository repo) {
        this.repo = repo;
    }

    // 좌측 리스트
    @GetMapping("/revisions")
    public List<RevisionListItem> getRevisions(@RequestParam String yyyymm) {
        return repo.findRevisionsByYyyymm(yyyymm);
    }

    // 우측 리스트
    @GetMapping("/details")
    public List<DetailItem> getDetails(@RequestParam String revDate,
                                       @RequestParam int rev,
                                       @RequestParam String yyyymm , 
                                       @RequestParam(required = false, defaultValue = "") String pumgyu,
                                       @RequestParam(required = false, defaultValue = "") String spec) {
        return repo.findDetails(revDate, rev, yyyymm , pumgyu , spec);
    }
}
