package com.serverside.dt.services;

import com.serverside.dt.dtos.ApplicationSettingsDTO;

public interface ApplicationSettingsService
{
    public ApplicationSettingsDTO updateLastPortfolioActivityViewedDate();
    public ApplicationSettingsDTO getLastPortfolioActivityViewedDate();
}
