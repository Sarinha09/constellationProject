package com.constellation.backend.service;

import com.constellation.backend.dto.CreateUserRequest;
import com.constellation.backend.dto.UserResponse;
import com.constellation.backend.model.User;
import com.constellation.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service //marcar classe como serviço gerenciado pelo spring
@RequiredArgsConstructor //lombok: cria um construtor para injetos todos os campos
public class UserService {

    private final UserRepository userRepository;

    public UserResponse create(CreateUserRequest request){

        //regra para não permitir email e username duplicado
        if(userRepository.existsByEmail(request.email())){
            throw new IllegalArgumentException("Este email já está em uso.");
        }
        if(userRepository.existsByUsername(request.username())){
            throw new IllegalArgumentException("Este username já está em uso.");
        }

        //Montar entity da entrada do DTO

        User user = new User();
        user.setUsername(request.username());
        user.setEmail(request.email());
        user.setPasswordHash(request.password());

        //salva no banco
        User savedUser = userRepository.save(user);
        return UserResponse.from(savedUser); //metodo para devolver o userResponse
    } 

    public List<UserResponse> findAll(){
        return userRepository.findAll()
        .stream()
        .map(UserResponse::from) //coverte em UserResponse todos da lista
        .toList();
    }

    public UserResponse findById(long id){
        User user = userRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado."));
        return UserResponse.from(user);
    }
    
}
