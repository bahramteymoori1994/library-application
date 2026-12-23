package com.example.library.services.impl.view;

import com.example.library.converters.view.UserPersonViewConverter;
import com.example.library.exceptions.InputNullException;
import com.example.library.model.dtos.view.UserViewDto;
import com.example.library.model.entities.Person;
import com.example.library.model.readers.UserView;
import com.example.library.repositories.view.UserViewRepository;
import com.example.library.services.view.UserPersonViewService;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

@Service
public class UserPersonViewServiceImpl implements UserPersonViewService {

    private final UserViewRepository userViewRepository;
    private final UserPersonViewConverter userPersonViewConverter;
    private final ResourceBundle RESOURCE_BUNDLE =  ResourceBundle.getBundle("resourceBundle");


    public UserPersonViewServiceImpl(UserViewRepository userViewRepository, UserPersonViewConverter userPersonViewConverter) {
        this.userViewRepository = userViewRepository;
        this.userPersonViewConverter = userPersonViewConverter;
    }

    public Specification<UserView> userSpecification(UserViewDto userViewDto){
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (userViewDto == null) {
                return cb.conjunction();
            }
            if (StringUtils.hasText(userViewDto.getUsername())) {
                predicates.add(cb.like(cb.lower(root.get("username")), userViewDto.getUsername()));
            }
            if (StringUtils.hasText(userViewDto.getEmail())) {
                predicates.add(cb.like(cb.lower(root.get("email")), userViewDto.getEmail()));
            }
            if (userViewDto.getActiveStatus() != null) {
                predicates.add(cb.equal(root.get("gender"), userViewDto.getActiveStatus()));
            }
            if (userViewDto.getCreatedDate() != null) {
                predicates.add(cb.equal(root.get("createdDate"), userViewDto.getCreatedDate()));
            }
            if (StringUtils.hasText(userViewDto.getCreatedBy())) {
                predicates.add(cb.like(cb.lower(root.get("createdBy")), userViewDto.getCreatedBy()));
            }
            if (StringUtils.hasText(userViewDto.getFirstName())) {
                predicates.add(cb.like(cb.lower(root.get("firstName")), userViewDto.getFirstName()));
            }
            if (StringUtils.hasText(userViewDto.getLastName())) {
                predicates.add(cb.like(cb.lower(root.get("lastName")), userViewDto.getLastName()));
            }
            if (StringUtils.hasText(userViewDto.getNationalCode())) {
                predicates.add(cb.like(cb.lower(root.get("nationalCode")), userViewDto.getNationalCode()));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }

    @Override
    public List<UserViewDto> findAll() {
        List<UserView>  userViews = userViewRepository.findAll().stream()
                .limit(10)
                .toList();

        return userPersonViewConverter.convertToListDto(userViews);
    }

    @Override
    public List<UserViewDto> userSearchSpecification(UserViewDto userViewDto) {
        if( userViewDto != null ){
            Specification<UserView> spec = userSpecification(userViewDto);
            List<UserView> usersView = userViewRepository.findAll(spec);
            return userPersonViewConverter.convertToListDto(usersView);
        }
        else{
            throw new InputNullException(Person.class, RESOURCE_BUNDLE.getString("person_input_null"));
        }
    }

}