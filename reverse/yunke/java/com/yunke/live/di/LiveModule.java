package com.yunke.live.di;
public final class LiveModule {

    public LiveModule()
    {
        return;
    }

    public final com.yunke.api.live.LiveService provideLiveService()
    {
        this = new com.yunke.live.LiveServiceBridge;
        this();
        return this;
    }
}
