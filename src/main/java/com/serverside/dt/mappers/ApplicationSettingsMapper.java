package com.serverside.dt.mappers;

import org.mapstruct.Mapper;
import com.serverside.dt.dtos.ApplicationSettingsDTO;
import com.serverside.dt.entities.ApplicationSettings;

@Mapper(componentModel = "spring")
public interface ApplicationSettingsMapper {

    ApplicationSettingsDTO toDTO(
            ApplicationSettings applicationSetting);

    ApplicationSettings toEntity(
            ApplicationSettingsDTO applicationSettingDTO);
}