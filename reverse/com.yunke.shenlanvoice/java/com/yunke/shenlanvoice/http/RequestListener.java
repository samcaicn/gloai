package com.yunke.shenlanvoice.http;
public abstract class RequestListener extends com.yunke.shenlanvoice.http.BaseRequestListener {

    public RequestListener()
    {
        return;
    }

    public abstract void onError(String p0);

    public abstract void onSuccess(String p0);
}
