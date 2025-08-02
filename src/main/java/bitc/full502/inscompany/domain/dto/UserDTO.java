package bitc.full502.inscompany.domain.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDTO {

    private int id;
    private String userId;
    private String password;
    private String name;
    private String phone;
    private String address;
}
