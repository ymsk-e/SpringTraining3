package jp.alhinc.springtraining.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import jp.alhinc.springtraining.entity.User;
import jp.alhinc.springtraining.form.CreateUserForm;
import jp.alhinc.springtraining.form.EditUserForm;
import jp.alhinc.springtraining.service.CreateUserService;
import jp.alhinc.springtraining.service.GetAllUsersService;
import jp.alhinc.springtraining.service.UpdateUserService;

@Controller
public class UsersController {

    @Autowired
    private GetAllUsersService getAllUsersService;

    @Autowired
    private CreateUserService createUserService;

    @Autowired
    private UpdateUserService updateUserService;

    @GetMapping("/users")
    public String index(Model model) {
        List<User> users = getAllUsersService.getAllUsers();
        model.addAttribute("users", users);
        return "users/index";
    }

    @GetMapping("/users/create")
    public String createForm(Model model) {
        model.addAttribute("form", new CreateUserForm());
        return "users/create";
    }

    @PostMapping("/users/create")
    public String create(@ModelAttribute("form") CreateUserForm form, Model model) {
        try {
            createUserService.create(form);
            return "redirect:/users"; 
        } catch (RuntimeException e) {
            model.addAttribute("form", form);
            model.addAttribute("errorMessage", "ログインIDが既に使用されています");
            return "users/create"; 
        }
    }

    @GetMapping("/users/edit/{id}")
    public String editForm(@PathVariable("id") Long id, Model model) {
        EditUserForm form = updateUserService.getForm(id);
        model.addAttribute("form", form);
        return "users/edit";
    }

    @PostMapping("/users/edit")
    public String edit(@ModelAttribute("form") EditUserForm form, Model model) {
        try {
            updateUserService.update(form);
            return "redirect:/users"; 
        } catch (RuntimeException e) {
            model.addAttribute("form", form);
            model.addAttribute("errorMessage", "ログインIDが既に使用されています");
            return "users/edit"; 
        }
    }

    @PostMapping("/users/toggle/{id}")
    public String toggle(@PathVariable("id") Long id, @RequestParam("action") String action) {
        if ("stop".equals(action)) {
            updateUserService.stopUser(id);
        } else if ("activate".equals(action)) {
            updateUserService.activateUser(id);
        }
        return "redirect:/users";
    }
}