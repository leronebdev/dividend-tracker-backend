package com.serverside.dt.dtos;


import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApplicationSettingsDTO{
       private String settingKey;
       private String settingValue;
       private LocalDateTime createdDate;
       private  LocalDateTime lastUpdatedDate; 
}
