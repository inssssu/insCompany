package bitc.full502.inscompany.controller;

import bitc.full502.inscompany.domain.entity.UserEntity;
import bitc.full502.inscompany.service.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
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

    @GetMapping("joinPage")
    public String join() {

        return "user/auth/joinPage";
    }

    @PostMapping("/joinPage")
    public String joinProcess(UserEntity user) {

        userService.save(user);

        return "redirect:/";
    }

//    @GetMapping("/check-id")
//    public Map<String, Boolean> checkUserId(@RequestParam String userId) {
//        boolean exists = userService.isUserIdExists(userId);
//        return Collections.singletonMap("exists", exists);
//    }

    @GetMapping("/check-userid")
    @ResponseBody
    public Map<String, Boolean> checkUserId(@RequestParam String userId) {
        boolean isDuplicate = userService.isUserIdDuplicate(userId);
        return Map.of("duplicate", isDuplicate);
    }
}
