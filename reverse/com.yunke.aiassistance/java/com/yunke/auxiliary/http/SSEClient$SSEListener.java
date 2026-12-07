package com.yunke.auxiliary.http;
public interface SSEClient$SSEListener {

    public abstract void onClose();

    public abstract void onError(Exception p0);

    public abstract void onError(okhttp3.Response p0);

    public abstract void onEvent(String p0);

    public abstract void onId(String p0);

    public abstract void onMessage(String p0);
}
