package com.project.page.flow.mapper;

import com.project.page.flow.dto.collection.CollectionFetchResponseDTO;
import com.project.page.flow.dto.collection.CollectionSaveRequestDTO;
import com.project.page.flow.entity.Collection;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CollectionMapper {

    Collection toSaveEntity(CollectionSaveRequestDTO dto);

    CollectionFetchResponseDTO toResponseDTO(Collection collection);

    List<CollectionFetchResponseDTO> toResponseDTOList(List<Collection> collections);
}
