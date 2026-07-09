package br.com.senac.projeto_spring_aula.todolist;
import br.com.senac.projeto_spring_aula.todolist.model.ListaEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/lista")
@RequiredArgsConstructor
public class ToDoListController {
    private final ListaRepository listaRepository;

    @PostMapping
    public void createTask(@RequestBody ListaEntity listaEntity){
        listaRepository.save(listaEntity);
    }
}
