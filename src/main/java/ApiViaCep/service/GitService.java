package ApiViaCep.service;

import ApiViaCep.dto.GitRespoDto;
import ApiViaCep.dto.GitUserDto;
import ApiViaCep.interfac.GitFein;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GitService {

    private final GitFein gitFein;

    public GitService(GitFein gitFein) {
        this.gitFein = gitFein;
    }


    public GitUserDto getUser (String usuario){
        return gitFein.buscarUsuario(usuario);
    }

    public List<GitRespoDto> getRepos (String repos){
         return gitFein.buscarRepositorio(repos);
    }
}
