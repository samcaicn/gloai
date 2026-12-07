package com.yunke.repository.net.base;
public interface INetworkRequiredInfo {

    public abstract String getAppVersionName();

    public abstract android.app.Application getApplicationContext();

    public abstract boolean isDebug();
}
