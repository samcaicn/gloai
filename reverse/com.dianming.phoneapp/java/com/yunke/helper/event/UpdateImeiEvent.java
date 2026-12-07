package com.yunke.helper.event;
public class UpdateImeiEvent implements s2.a {
    private String imei;

    public UpdateImeiEvent()
    {
        return;
    }

    public String getImei()
    {
        return this.imei;
    }

    public com.yunke.helper.event.UpdateImeiEvent setImei(String p1)
    {
        this.imei = p1;
        return this;
    }
}
