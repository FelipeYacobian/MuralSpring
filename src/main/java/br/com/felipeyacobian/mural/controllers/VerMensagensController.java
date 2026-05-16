package br.com.felipeyacobian.mural.controllers;

import br.com.felipeyacobian.mural.dto.ListedMessage;
import br.com.felipeyacobian.mural.repositories.MessageRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;

@Controller
public class VerMensagensController {

    private final MessageRepository repository;

    public VerMensagensController(MessageRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/mensagens")
    public String mensagens(Model model) {

        var listed =
                new ArrayList<ListedMessage>();

        repository.getMessages().forEach(m -> {

            listed.add(
                    new ListedMessage(
                            m.getFrom(),
                            m.getTo(),
                            m.getMessage(),
                            m.getTimestamp()
                    )
            );
        });

        model.addAttribute(
                "messages",
                listed
        );

        return "mensagens";
    }
}