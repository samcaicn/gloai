package com.yunke.enterprise.service.common.usage;
public interface AppForegroundListener {

    public abstract void onFailed();

    public abstract void onSuccess();
}
