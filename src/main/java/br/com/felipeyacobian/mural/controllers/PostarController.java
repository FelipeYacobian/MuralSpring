package br.com.felipeyacobian.mural.controllers;

import br.com.felipeyacobian.mural.dto.SendMessageForm;
import br.com.felipeyacobian.mural.repositories.Message;
import br.com.felipeyacobian.mural.repositories.MessageRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class PostarController {

    private final MessageRepository repository;

    public PostarController(MessageRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/postar")
    public String get(Model model) {

        model.addAttribute(
                "sendMessageForm",
                new SendMessageForm()
        );

        return "postar";
    }

    @PostMapping("/postar")
    public String post(
            @Valid @ModelAttribute SendMessageForm form,
            BindingResult result,
            RedirectAttributes redirectAttributes
    ) {

        if (!form.getFrom().trim().equals("")
                && form.getFrom().equals(form.getTo())) {

            result.reject(
                    "FromAndToSame",
                    "From and to are the same"
            );
        }

        if (result.hasErrors()) {
            return "postar";
        }

        Message message = new Message();

        message.setFrom(form.getFrom());
        message.setTo(form.getTo());
        message.setMessage(form.getMessage());

        repository.save(message);

        redirectAttributes.addFlashAttribute(
                "success",
                "Mensagem enviada com sucesso"
        );

        return "redirect:/mensagens";
    }
}