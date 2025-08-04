package bitc.full502.inscompany.service.board;

import bitc.full502.inscompany.domain.dto.BoardDTO;
import bitc.full502.inscompany.domain.entity.BoardEntity;
import bitc.full502.inscompany.domain.repository.BoardRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BoardServiceImpl implements BoardService {

    private final BoardRepository boardRepository;

    @Override
    public void save(BoardDTO dto) {

    }

    @Override
    public List<BoardEntity> findBoardAll() {
        return boardRepository.findAll();
    }

    @Transactional
    public void incrementViewCount(int id) {
        BoardEntity board = boardRepository.findById(id);
        board.setViewCount(board.getViewCount() + 1);
    }

    @Override
    public BoardDTO findById(int id) {
        return null;
    }

    @Override
    public void boardWrite(BoardDTO dto) {

        BoardEntity entity = dto.toEntity();
        boardRepository.save(entity);
    }
}
