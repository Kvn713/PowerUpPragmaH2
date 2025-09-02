package co.com.pragma.crediya.api.mapper;

import co.com.pragma.crediya.api.dto.CreateApplicationDTO;
import co.com.pragma.crediya.api.dto.ResponseApplicationDTO;
import co.com.pragma.crediya.model.application.Application;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ApplicationDTOMapper {
    Application toModel(CreateApplicationDTO createApplicationDTO);
    ResponseApplicationDTO toResponse(Application application);
}
