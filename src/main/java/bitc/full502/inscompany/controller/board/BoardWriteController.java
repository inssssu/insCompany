package bitc.full502.inscompany.controller.board;

import bitc.full502.inscompany.domain.dto.BoardDTO;
import bitc.full502.inscompany.domain.dto.UserDTO;
import bitc.full502.inscompany.service.board.BoardService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/board")
@RequiredArgsConstructor
public class BoardWriteController {

    private final BoardService boardService;

    @GetMapping("/boardWrite")
    public String boardWrite(Model model, HttpSession session) {

        BoardDTO board = new BoardDTO();
        model.addAttribute("board", board);

        return "user/board/boardWritePage";
    }

    @PostMapping("/boardWrite")
    public String boardWrite(@ModelAttribute BoardDTO dto, HttpSession session) {

//        UserDTO loginUser = (UserDTO) session.getAttribute("loginUser");
//        if (loginUser == null) {
//            return "redirect:/auth/login";
//        }

        boardService.boardWrite(dto);



        return "/user/board/boardListPage";
    }
}
