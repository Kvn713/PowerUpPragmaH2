package co.com.pragma.crediya.api.mapper;

import co.com.pragma.crediya.api.dto.CreateApplicationDTO;
import co.com.pragma.crediya.api.dto.ResponseApplicationDTO;
import co.com.pragma.crediya.api.dto.ResponseApplicationListDTO;
import co.com.pragma.crediya.model.application.Application;
import co.com.pragma.crediya.model.applicationlist.ApplicationList;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ApplicationDTOMapper {
    Application toModel(CreateApplicationDTO createApplicationDTO);
    ResponseApplicationDTO toResponse(Application application);
    ResponseApplicationListDTO toResponse(ApplicationList applicationList);
}
