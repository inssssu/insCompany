package bitc.full502.inscompany.domain.dto;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BoardDTO {

    private int id;
    private String title;
    private String description;
    private int viewCount;
    private String writer;
    private LocalDate createDate;
}
