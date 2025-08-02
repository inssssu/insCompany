package bitc.full502.inscompany.service.user;

import bitc.full502.inscompany.domain.dto.UserDTO;
import bitc.full502.inscompany.domain.entity.UserEntity;
import bitc.full502.inscompany.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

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
        return userRepository.findByUserId(userId).isPresent();
    }

    @Override
    public UserDTO login(String userId, String password) {

        Optional<UserEntity> result = userRepository.findByUserId(userId);
        if (result.isPresent() &&  result.get().getPassword().equals(password)) {
            UserEntity user =  result.get();

            return UserDTO.builder()
                    .id(user.getId())
                    .userId(user.getUserId())
                    .name(user.getName())
                    .phone(user.getPhone())
                    .address(user.getAddress())
                    .build();
        }

        return null;
    }


}
