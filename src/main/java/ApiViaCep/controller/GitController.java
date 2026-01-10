package ApiViaCep.controller;

import ApiViaCep.dto.GitRespoDto;
import ApiViaCep.dto.GitUserDto;
import ApiViaCep.service.GitService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/v1")
public class GitController {

    private final GitService gitService;

    public GitController(GitService gitService) {
        this.gitService = gitService;
    }

    @GetMapping("/users/{nome}")
    public GitUserDto get (@PathVariable String nome){
        return gitService.getUser(nome);
    }

    @GetMapping("/users/{nome}/repos")
    public List<GitRespoDto> list (@PathVariable String nome){
        return gitService.getRepos(nome);
    }
}
