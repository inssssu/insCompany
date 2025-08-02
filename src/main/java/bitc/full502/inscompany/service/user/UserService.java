package bitc.full502.inscompany.service.user;

import bitc.full502.inscompany.domain.entity.UserEntity;

public interface UserService {

    void save(UserEntity id);

    boolean isUserIdDuplicate(String userId);
}
