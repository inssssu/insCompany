package bitc.full502.inscompany.service.user;

import bitc.full502.inscompany.domain.entity.UserEntity;
import bitc.full502.inscompany.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;


    @Override
    public void save(UserEntity id) {
        userRepository.save(id);
    }

    @Override
    public boolean isUserIdDuplicate(String userId) {
        return userRepository.existsByUserId(userId);
    }


}
