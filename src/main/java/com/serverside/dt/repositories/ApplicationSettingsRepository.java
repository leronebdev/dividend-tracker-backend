package com.serverside.dt.repositories;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.serverside.dt.entities.ApplicationSettings;

public interface ApplicationSettingsRepository
        extends JpaRepository<ApplicationSettings, String> {

    Optional<ApplicationSettings> findBySettingKey(String settingKey);
}