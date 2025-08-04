package bitc.full502.inscompany.service.board;

import bitc.full502.inscompany.domain.dto.BoardDTO;
import bitc.full502.inscompany.domain.entity.BoardEntity;

import java.util.List;

public interface BoardService {

    void save(BoardDTO dto);

    List<BoardEntity> findBoardAll();

    void incrementViewCount(int id);

    BoardDTO findById(int id);

    void boardWrite(BoardDTO board);
}
