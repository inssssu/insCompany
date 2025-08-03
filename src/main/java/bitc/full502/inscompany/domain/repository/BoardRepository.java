package bitc.full502.inscompany.domain.repository;

import bitc.full502.inscompany.domain.dto.BoardDTO;
import bitc.full502.inscompany.domain.entity.BoardEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BoardRepository extends JpaRepository<BoardEntity, Integer> {

    BoardEntity findById(int id);

    List<BoardEntity> findAll();
}
