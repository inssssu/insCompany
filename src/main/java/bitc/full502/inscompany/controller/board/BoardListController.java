package bitc.full502.inscompany.controller.board;

import bitc.full502.inscompany.domain.dto.BoardDTO;
import bitc.full502.inscompany.domain.dto.UserDTO;
import bitc.full502.inscompany.domain.entity.BoardEntity;
import bitc.full502.inscompany.service.board.BoardService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/board")
@RequiredArgsConstructor
public class BoardListController {

    private final BoardService boardService;

    @GetMapping("/boardList")
    public String boardList(Model model) {

        List<BoardEntity> boardList = boardService.findBoardAll();
        model.addAttribute("boardList", boardList);

        return "user/board/boardListPage";
    }

    @GetMapping("/boardList/{id}")
    public String boardDetail(@PathVariable int id, Model model) {

        boardService.incrementViewCount(id);
        BoardDTO dto = boardService.findById(id);
        model.addAttribute("board", dto);

        return "/user/board/boardDetailPage";
    }


}
