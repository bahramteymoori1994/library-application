package com.example.library.services.impl.view;

import com.example.library.converters.view.RoleViewConverter;
import com.example.library.exceptions.InputNullException;
import com.example.library.model.dtos.view.RoleViewDto;
import com.example.library.model.entities.Person;
import com.example.library.model.readers.RoleView;
import com.example.library.repositories.view.RoleViewRepository;
import com.example.library.services.view.RoleViewService;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

@Service
public class RoleViewServiceImpl implements RoleViewService {
    private final RoleViewRepository roleViewRepository;
    private final RoleViewConverter roleViewConverter;
    private final ResourceBundle RESOURCE_BUNDLE =  ResourceBundle.getBundle("resourceBundle");

    public RoleViewServiceImpl(RoleViewRepository roleViewRepository, RoleViewConverter roleViewConverter) {
        this.roleViewRepository = roleViewRepository;
        this.roleViewConverter = roleViewConverter;
    }

    @Override
    public List<RoleViewDto> findAll() {
        return roleViewConverter.convertToListDto(roleViewRepository.findAll().stream()
                .limit(10)
                .toList());
    }

    @Override
    public List<RoleViewDto> findAllRolesSpecification(RoleViewDto roleViewDto) {
        if( roleViewDto != null ){
            Specification<RoleView> spec = roleSpecification(roleViewDto);
            List<RoleView> roles = roleViewRepository.findAll(spec);
            return roleViewConverter.convertToListDto(roles);
        }
        else{
            throw new InputNullException(Person.class, RESOURCE_BUNDLE.getString("person_input_null"));
        }
    }

    public Specification<RoleView> roleSpecification(RoleViewDto roleViewDto){
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (roleViewDto == null) {
                return cb.conjunction();
            }
            if (StringUtils.hasText(roleViewDto.getRoleEnName())) {
                predicates.add(cb.equal(root.get("roleEnName"), roleViewDto.getRoleEnName()));
            }
            if (StringUtils.hasText(roleViewDto.getRoleFaName())) {
                predicates.add(cb.equal(root.get("roleFaName"), roleViewDto.getRoleFaName()));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}