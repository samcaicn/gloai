package com.yunke.module_auxiliary.http;
public interface CallScriptSseClient$Listener {

    public abstract void onClose();

    public abstract void onError(Exception p0);

    public abstract void onEvent(String p0, String p1);

    public abstract void onNonSse(String p0);
}
