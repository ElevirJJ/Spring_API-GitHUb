package ApiViaCep.interfac;

import ApiViaCep.dto.GitRespoDto;
import ApiViaCep.dto.GitUserDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(url = "https://api.github.com/", name = "github")
public interface GitFein {

    @GetMapping("/users/{nome}")
    GitUserDto buscarUsuario (@PathVariable String nome);

    @GetMapping("/users/{nome}/repos")
    List<GitRespoDto> buscarRepositorio(@PathVariable String nome);
}
