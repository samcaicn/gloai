package com.yunke.whats4b.net.request;
public class UpdateAppBody implements com.yunke.whats4b.net.request.Body {
    private String imei;
    private int platform;
    private String version;

    public UpdateAppBody()
    {
        return;
    }

    public com.yunke.whats4b.net.request.UpdateAppBody imei(String p1)
    {
        this.imei = p1;
        return this;
    }

    public com.yunke.whats4b.net.request.UpdateAppBody platform(int p1)
    {
        this.platform = p1;
        return this;
    }

    public com.yunke.whats4b.net.request.UpdateAppBody version(String p1)
    {
        this.version = p1;
        return this;
    }
}
