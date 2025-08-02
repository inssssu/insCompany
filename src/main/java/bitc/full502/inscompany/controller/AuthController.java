package bitc.full502.inscompany.controller;

import bitc.full502.inscompany.domain.dto.UserDTO;
import bitc.full502.inscompany.domain.entity.UserEntity;
import bitc.full502.inscompany.service.user.UserService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @GetMapping("join")
    public String join() {

        return "user/auth/joinPage";
    }

    @PostMapping("/join")
    public String joinProcess(UserEntity user) {

        userService.save(user);

        return "redirect:/auth/login";
    }

    // 아이디 중복확인 기능

    @GetMapping("/check-userid")
    @ResponseBody
    public Map<String, Boolean> checkUserId(@RequestParam String userId) {
        boolean isDuplicate = userService.isUserIdDuplicate(userId);
        return Map.of("duplicate", isDuplicate);
    }

   @GetMapping("/login")
    public String login(Model model) {

        model.addAttribute("userDTO", new UserDTO());
        return "user/auth/loginPage";
    }

    @PostMapping("/login")
    public String login(@ModelAttribute UserDTO userDTO, HttpSession session, Model model) {
        UserDTO userLogin = userService.login(userDTO.getUserId(), userDTO.getPassword());

        if (userLogin != null) {
            session.setAttribute("user", userLogin);
            session.setMaxInactiveInterval(60 * 60 * 12);
            return "redirect:/";
        } else {
            model.addAttribute("error", "사용자 정보를 확인해주세요");
            return "user/auth/loginPage";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}