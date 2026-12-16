package tn.esprit.autolocapi.mapper;
import org.mapstruct.Mapper ;

import tn.esprit.autolocapi.domain.Client;
import tn.esprit.autolocapi.dto.ClientRequestDto;
import tn.esprit.autolocapi.dto.ClientResponseDto;

@Mapper(componentModel = "spring")
public interface ClientMapper {


    Client toEntity(ClientRequestDto dto);

    ClientResponseDto toDto(Client client);
}
