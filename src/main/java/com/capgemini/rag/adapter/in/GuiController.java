package com.capgemini.rag.adapter.in;

import com.capgemini.rag.application.port.in.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class GuiController {

    private final UploadFilesUc uploadFilesUc;
    private final GetFilesFromContextUc getFilesFromContextUc;
    private final CreateConversationUc createConversationUc;
    private final GetConversationUc getConversationUc;
    private final GetConversationsUc getConversationsUc;
    private final SendMessageUc sendMessageUc;
    private final DeleteConversationUc deleteConversationUc;
    private final DeleteFileUc deleteFileUc;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("conversations", getConversationsUc.get());
        model.addAttribute("files", getFilesFromContextUc.get());
        return "dashboard";
    }

    @PostMapping("/conversations")
    public String createConversation(@RequestParam String title, RedirectAttributes ra) {
        var conversation = createConversationUc.create(title);
        ra.addFlashAttribute("success", "Conversation created.");
        return "redirect:/conversations/" + conversation.getId();
    }

    @GetMapping("/conversations/{id}")
    public String conversation(@PathVariable Long id, Model model) {
        var conversation = getConversationUc.get(id);
        model.addAttribute("conversation", conversation);
        return "conversation";
    }

    @PostMapping("/conversations/{id}/messages")
    public String sendMessage(@PathVariable Long id, @RequestParam String content) {
        sendMessageUc.send(new SendMessageCommand(id, content));
        return "redirect:/conversations/" + id;
    }

    @PostMapping("conversations/{id}/delete")
    public String deleteConversation(@PathVariable Long id, RedirectAttributes ra) {
        deleteConversationUc.delete(id);
        ra.addFlashAttribute("success", "Conversation deleted.");
        return "redirect:/";
    }

    @PostMapping("/files/upload")
    public String upload(@RequestParam("files") List<MultipartFile> files, RedirectAttributes ra) {
        uploadFilesUc.upload(files);
        ra.addFlashAttribute("success", files.size() + " file(s) uploaded.");
        return "redirect:/";
    }

    @PostMapping("/files/{id}/delete")
    public String deleteFile(@PathVariable Long id, RedirectAttributes ra) {
        deleteFileUc.delete(id);
        ra.addFlashAttribute("success", "File deleted.");
        return "redirect:/";
    }
}
