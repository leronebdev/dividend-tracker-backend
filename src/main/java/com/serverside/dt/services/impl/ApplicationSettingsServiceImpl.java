package com.serverside.dt.services.impl;
import java.time.LocalDateTime;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.serverside.dt.dtos.ApplicationSettingsDTO;
import com.serverside.dt.entities.ApplicationSettings;
import com.serverside.dt.enums.ApplicationSettingKey;
import com.serverside.dt.mappers.ApplicationSettingsMapper;
import com.serverside.dt.repositories.ApplicationSettingsRepository;
import com.serverside.dt.services.ApplicationSettingsService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class ApplicationSettingsServiceImpl implements ApplicationSettingsService
{
    private final ApplicationSettingsRepository repository;
    private final ApplicationSettingsMapper mapper;
    @Transactional
    @Override
    public ApplicationSettingsDTO updateLastPortfolioActivityViewedDate() {
	LocalDateTime now = LocalDateTime.now();
	ApplicationSettings setting = repository.findBySettingKey(ApplicationSettingKey.LAST_PORTFOLIO_ACTIVITY_VIEWED_DATE.name())
		.orElseThrow(() -> new EntityNotFoundException("Application Setting not found"));
	setting.setSettingValue(now.toString());
	setting.setLastUpdatedDate(now);
	return mapper.toDTO(repository.save(setting));
    }
    @Override
    public ApplicationSettingsDTO getLastPortfolioActivityViewedDate() {
	return repository.findBySettingKey(ApplicationSettingKey.LAST_PORTFOLIO_ACTIVITY_VIEWED_DATE.name()).map(mapper::toDTO)
		.orElseThrow(() -> new EntityNotFoundException("Application Setting not found"));
    }
}
