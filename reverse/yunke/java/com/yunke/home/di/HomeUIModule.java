package com.yunke.home.di;
public final class HomeUIModule {

    public HomeUIModule()
    {
        return;
    }

    public final com.yunke.api.home.b provideHomeUIService()
    {
        return com.yunke.home.YKHomeUIService.Companion.getInstance();
    }
}
